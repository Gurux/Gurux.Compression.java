// --------------------------------------------------------------------------
// Gurux Ltd
//
// Copyright (c) Gurux Ltd.
//
// This file is part of Gurux Device Framework.
//
// Commit: $Format:%H$
// Date:   $Format:%cI$
//
// This software is available under either of the following licenses:
//
// 1. GNU General Public License, version 2 only (GPL-2.0-only).
//    See the LICENSE file included with this distribution.
//
// 2. A commercial license granted by Gurux Ltd under a separate written
//    agreement. Use under this option requires a valid commercial license
//    and is governed by the terms of that agreement.
//
// If you have not obtained a commercial license from Gurux Ltd,
// use of this software is governed by GPL-2.0-only.
//
// Commercial licensing: https://www.gurux.fi/
//
// SPDX-License-Identifier: GPL-2.0-only OR LicenseRef-Gurux-Commercial
// --------------------------------------------------------------------------
package gurux.compression.enums;

/** Selects bounded streams or independent packets; enum order matches .NET values. */
public enum CompressionMode {
    /** Uses bounded history and REINIT when history or dictionary fills. */
    STREAM(0),
    /** Handles each call as one independent packet and freezes a full dictionary. */
    PACKET(1);

    /** Stable numeric value matching the .NET CompressionMode. */
    private final int value;

    /** Stores the negotiated mode identifier.
     * @param value Stable mode identifier.
     */
    CompressionMode(int value) {
        this.value = value;
    }

    /** Returns the stable mode identifier.
     * @return Zero for Stream, one for Packet.
     */
    public int getValue() {
        return value;
    }
}
