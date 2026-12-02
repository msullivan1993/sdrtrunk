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
package io.github.dsheirer.source.tuner;

import io.github.dsheirer.source.tuner.test.TestTunerController;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Verifies that user frequency limits are tracked separately from the hardware tunable range.
 */
public class TunerControllerFrequencyLimitsTest
{
    private static final long HARDWARE_MINIMUM = 24_000_000L;
    private static final long HARDWARE_MAXIMUM = 1_800_000_000L;

    /**
     * Test controller with a 24-1800 MHz hardware range, like an Airspy.
     */
    private static TunerController controller()
    {
        TunerController controller = new TestTunerController();
        controller.setFrequencyExtents(HARDWARE_MINIMUM, HARDWARE_MAXIMUM);
        return controller;
    }

    @Test
    public void fullRangeIsNotLimited()
    {
        TunerController controller = controller();
        assertFalse(controller.hasFrequencyLimits());

        controller.setFrequencyLimits(HARDWARE_MINIMUM, HARDWARE_MAXIMUM);
        assertFalse(controller.hasFrequencyLimits());
    }

    @Test
    public void narrowLimitsAreLimitedAndPreserveHardwareRange()
    {
        TunerController controller = controller();
        controller.setFrequencyLimits(450_000_000L, 460_000_000L);

        assertTrue(controller.hasFrequencyLimits());
        assertEquals(450_000_000L, controller.getMinimumFrequency());
        assertEquals(460_000_000L, controller.getMaximumFrequency());
        assertEquals(HARDWARE_MINIMUM, controller.getHardwareMinimumFrequency());
        assertEquals(HARDWARE_MAXIMUM, controller.getHardwareMaximumFrequency());
    }

    @Test
    public void resetToFullRangeClearsLimited()
    {
        TunerController controller = controller();
        controller.setFrequencyLimits(450_000_000L, 460_000_000L);
        controller.setFrequencyLimits(HARDWARE_MINIMUM, HARDWARE_MAXIMUM);
        assertFalse(controller.hasFrequencyLimits());
    }

    @Test
    public void slightlyNarrowedEditorRangeIsNotLimited()
    {
        //e.g. an editor whose full range constants are narrower than the controller's hardware constants
        TunerController controller = controller();
        controller.setFrequencyLimits(52_000_000L, 1_700_000_000L);
        assertFalse(controller.hasFrequencyLimits());
    }

    @Test
    public void zeroLimitsAreIgnored()
    {
        TunerController controller = controller();
        controller.setFrequencyLimits(450_000_000L, 460_000_000L);
        controller.setFrequencyLimits(0, 0);
        assertEquals(450_000_000L, controller.getMinimumFrequency());
        assertEquals(460_000_000L, controller.getMaximumFrequency());
        assertTrue(controller.hasFrequencyLimits());
    }
}
