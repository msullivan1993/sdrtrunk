/*
 * *****************************************************************************
 * Copyright (C) 2014-2021 Dennis Sheirer
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 * ****************************************************************************
 */

package io.github.dsheirer.module.decode.mdc1200.identifier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.dsheirer.identifier.Role;
import io.github.dsheirer.protocol.Protocol;
import org.junit.jupiter.api.Test;

/**
 * Tests the streaming value and emergency flag of the MDC-1200 calling radio identifier.
 */
public class MDC1200IdentifierStreamingTest
{
    @Test
    public void digitOnlyUnitIdStreamsWithSameDigits()
    {
        assertEquals(1234, MDC1200Identifier.createFrom(0x1234).getStreamingValue());
        assertEquals(9999, MDC1200Identifier.createFrom(0x9999).getStreamingValue());
        assertEquals(1, MDC1200Identifier.createFrom(0x0001).getStreamingValue());
    }

    @Test
    public void hexUnitIdStreamsAboveDigitOnlyRange()
    {
        assertEquals(10000 + 0x96E4, MDC1200Identifier.createFrom(0x96E4).getStreamingValue());
        assertEquals(10000 + 0x000A, MDC1200Identifier.createFrom(0x000A).getStreamingValue());
    }

    @Test
    public void emergencyFlagAndRole()
    {
        MDC1200Identifier normal = MDC1200Identifier.createFrom(0x1234);
        MDC1200Identifier emergency = MDC1200Identifier.createFrom(0x1234, true);
        assertFalse(normal.isEmergency());
        assertTrue(emergency.isEmergency());
        assertEquals(Role.FROM, emergency.getRole());
        assertEquals(Protocol.MDC1200, emergency.getProtocol());
        assertEquals(normal, emergency);
    }
}
