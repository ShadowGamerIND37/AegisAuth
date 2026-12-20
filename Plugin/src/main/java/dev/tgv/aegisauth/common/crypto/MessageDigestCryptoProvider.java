/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package dev.tgv.aegisauth.common.crypto;

import dev.tgv.aegisauth.api.crypto.CryptoProvider;
import dev.tgv.aegisauth.api.crypto.HashedPassword;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

public class MessageDigestCryptoProvider implements CryptoProvider {

    private final SecureRandom random;
    private final String mdAlgorithm;
    private final String identifier;

    public MessageDigestCryptoProvider(String identifier) {
        this(identifier, identifier);
    }

    public MessageDigestCryptoProvider(String identifier, String md) {
        this.identifier = identifier;
        this.mdAlgorithm = md;

        random = new SecureRandom();

        try {
            // Validate the algorithm eagerly so a bad name still fails fast at registration
            MessageDigest.getInstance(md);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    protected String randomSalt() {
        byte[] bytes = new byte[16];
        this.random.nextBytes(bytes);
        return String.format("%016x", new BigInteger(1, bytes));
    }

    protected String plainHash(String input) {
        byte[] inputBytes = input.getBytes();
        byte[] hashedBytes;
        try {
            // MessageDigest instances are not thread-safe and logins hash concurrently
            hashedBytes = MessageDigest.getInstance(mdAlgorithm).digest(inputBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        return String.format("%064x", new BigInteger(1, hashedBytes));
    }

    @Override
    public HashedPassword createHash(String password) {
        var salt = randomSalt();
        var plain = plainHash(password);
        var hash = plainHash(plain + salt);
        return new HashedPassword(hash, salt, getIdentifier());
    }

    @Override
    public boolean matches(String input, HashedPassword password) {
        var salt = password.salt();
        var hash = password.hash();
        var hashedInput = salt == null ? plainHash(input) : plainHash(plainHash(input) + salt);
        return hashedInput.equals(hash);
    }

    @Override
    public String getIdentifier() {
        return identifier;
    }

}
