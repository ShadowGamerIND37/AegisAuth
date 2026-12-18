/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package xyz.kyngs.aegisauth.common.image;

import xyz.kyngs.aegisauth.api.image.ImageProjector;
import xyz.kyngs.aegisauth.common.AuthenticHandler;
import xyz.kyngs.aegisauth.common.AuthenticAegisAuth;

public abstract class AuthenticImageProjector<P, S> extends AuthenticHandler<P, S> implements ImageProjector<P> {

    public AuthenticImageProjector(AuthenticAegisAuth<P, S> plugin) {
        super(plugin);
    }

    public abstract void enable();

}
