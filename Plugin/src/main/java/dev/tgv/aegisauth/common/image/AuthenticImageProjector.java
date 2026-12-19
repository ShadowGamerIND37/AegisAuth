/*
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package dev.tgv.aegisauth.common.image;

import dev.tgv.aegisauth.api.image.ImageProjector;
import dev.tgv.aegisauth.common.AuthenticHandler;
import dev.tgv.aegisauth.common.AuthenticAegisAuth;

public abstract class AuthenticImageProjector<P, S> extends AuthenticHandler<P, S> implements ImageProjector<P> {

    public AuthenticImageProjector(AuthenticAegisAuth<P, S> plugin) {
        super(plugin);
    }

    public abstract void enable();

}
