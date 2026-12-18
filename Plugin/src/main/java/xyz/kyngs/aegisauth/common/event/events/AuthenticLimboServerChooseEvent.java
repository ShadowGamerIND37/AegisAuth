/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package xyz.kyngs.aegisauth.common.event.events;

import org.jetbrains.annotations.Nullable;
import xyz.kyngs.aegisauth.api.AegisAuthPlugin;
import xyz.kyngs.aegisauth.api.database.User;
import xyz.kyngs.aegisauth.api.event.events.LimboServerChooseEvent;
import xyz.kyngs.aegisauth.common.event.AuthenticServerChooseEvent;

public class AuthenticLimboServerChooseEvent<P, S> extends AuthenticServerChooseEvent<P, S> implements LimboServerChooseEvent<P, S> {
    public AuthenticLimboServerChooseEvent(@Nullable User user, P player, AegisAuthPlugin<P, S> plugin) {
        super(user, player, plugin);
    }
}
