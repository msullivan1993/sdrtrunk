/*
 * *****************************************************************************
 * Copyright (C) 2014-2026 Dennis Sheirer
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
package io.github.dsheirer.source.tuner.manager;

import io.github.dsheirer.settings.source.TunerAllocationMode;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Verifies the candidate tuner ordering for each tuner allocation mode.
 */
public class TunerAllocationOrderTest
{
    //Discovery order: the unlimited spare is discovered first, as when it sits on a lower USB bus/port
    private static final List<String> TUNERS = List.of("spare", "uhf-450", "uhf-460");
    private static final Predicate<String> LIMITED = Set.of("uhf-450", "uhf-460")::contains;

    @Test
    public void anyKeepsDiscoveryOrder()
    {
        assertEquals(TUNERS, TunerManager.orderForAllocation(TUNERS, TunerAllocationMode.ANY, LIMITED));
    }

    @Test
    public void nullModeKeepsDiscoveryOrder()
    {
        assertEquals(TUNERS, TunerManager.orderForAllocation(TUNERS, null, LIMITED));
    }

    @Test
    public void preferLimitedPutsLimitedTunersFirst()
    {
        assertEquals(List.of("uhf-450", "uhf-460", "spare"),
            TunerManager.orderForAllocation(TUNERS, TunerAllocationMode.PREFER_LIMITED, LIMITED));
    }

    @Test
    public void limitedOnlyExcludesUnlimitedTuners()
    {
        assertEquals(List.of("uhf-450", "uhf-460"),
            TunerManager.orderForAllocation(TUNERS, TunerAllocationMode.LIMITED_ONLY, LIMITED));
    }

    @Test
    public void limitedOnlyWithoutLimitedTunersUsesAllTuners()
    {
        assertEquals(TUNERS, TunerManager.orderForAllocation(TUNERS, TunerAllocationMode.LIMITED_ONLY, t -> false));
    }

    @Test
    public void emptyCandidatesStayEmpty()
    {
        assertEquals(List.of(), TunerManager.orderForAllocation(List.<String>of(), TunerAllocationMode.LIMITED_ONLY,
            LIMITED));
    }
}
