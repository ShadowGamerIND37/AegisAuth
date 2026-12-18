/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package xyz.kyngs.aegisauth.common.event.events;

import org.jetbrains.annotations.Nullable;
import xyz.kyngs.aegisauth.api.AegisAuthPlugin;
import xyz.kyngs.aegisauth.api.crypto.HashedPassword;
import xyz.kyngs.aegisauth.api.database.User;
import xyz.kyngs.aegisauth.api.event.events.PasswordChangeEvent;
import xyz.kyngs.aegisauth.common.event.AuthenticPlayerBasedEvent;

public class AuthenticPasswordChangeEvent<P, S> extends AuthenticPlayerBasedEvent<P, S> implements PasswordChangeEvent<P, S> {
    private final HashedPassword oldPassword;

    public AuthenticPasswordChangeEvent(@Nullable User user, @Nullable P player, AegisAuthPlugin<P, S> plugin, HashedPassword oldPassword) {
        super(user, player, plugin);
        this.oldPassword = oldPassword;
    }

    @Override
    public HashedPassword getOldPassword() {
        return oldPassword;
    }
}
