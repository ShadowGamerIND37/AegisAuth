/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package xyz.kyngs.aegisauth.common.listener;

import java.util.concurrent.TimeUnit;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

import xyz.kyngs.aegisauth.api.event.events.AuthenticatedEvent;
import xyz.kyngs.aegisauth.api.event.events.WrongPasswordEvent;
import xyz.kyngs.aegisauth.api.event.events.WrongPasswordEvent.AuthenticationSource;
import xyz.kyngs.aegisauth.common.AuthenticAegisAuth;
import xyz.kyngs.aegisauth.common.config.ConfigurationKeys;

public class LoginTryListener<P, S> {

    private final AuthenticAegisAuth<P, S> plugin;
    private final Cache<P, Integer> loginTries;

    public LoginTryListener(AuthenticAegisAuth<P, S> aegisAuth) {
        this.plugin = aegisAuth;
        this.loginTries = Caffeine.newBuilder()
                .expireAfterAccess(plugin.getConfiguration().get(ConfigurationKeys.MILLISECONDS_TO_EXPIRE_LOGIN_ATTEMPTS), TimeUnit.MILLISECONDS)
                .build();
        aegisAuth.getEventProvider().subscribe(aegisAuth.getEventTypes().wrongPassword, this::onWrongPassword);
        aegisAuth.getEventProvider().subscribe(aegisAuth.getEventTypes().authenticated, this::onAuthenticated);
    }

    private void onWrongPassword(WrongPasswordEvent<P, S> wrongPasswordEvent) {
        AuthenticationSource source = wrongPasswordEvent.getSource();
        if (source != AuthenticationSource.LOGIN && source != AuthenticationSource.TOTP)
            return;
        if (plugin.getConfiguration().get(ConfigurationKeys.MAX_LOGIN_ATTEMPTS) == -1)
            return;
        // if key do not exists, put 1 as value
        // otherwise sum 1 to the value linked to key
        int currentLoginTry = loginTries.asMap().merge(wrongPasswordEvent.getPlayer(), 1, Integer::sum);
        if (currentLoginTry >= plugin.getConfiguration().get(ConfigurationKeys.MAX_LOGIN_ATTEMPTS)) {
            String kickMessage = source == AuthenticationSource.LOGIN ? "kick-error-password-wrong" : "kick-error-totp-wrong";
            plugin.getPlatformHandle().kick(wrongPasswordEvent.getPlayer(), plugin.getMessages().getMessage(kickMessage));
        }
    }

    private void onAuthenticated(AuthenticatedEvent<P, S> authenticatedEvent) {
        loginTries.invalidate(authenticatedEvent.getPlayer());
    }

}
