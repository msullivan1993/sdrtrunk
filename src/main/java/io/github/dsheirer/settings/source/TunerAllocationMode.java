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

package io.github.dsheirer.settings.source;

/**
 * Controls the order in which the tuner manager offers tuners when allocating a channel that does not have a
 * preferred tuner (or whose preferred tuner can't source it).  A tuner is frequency-limited when the user has
 * narrowed its Min/Max frequency limits in the tuner editor.
 */
public enum TunerAllocationMode
{
    /**
     * Legacy behavior: tuners are tried in discovery order, regardless of frequency limits.
     */
    ANY("Any available tuner"),

    /**
     * Frequency-limited tuners are tried first.  Unlimited tuners are only used when no limited tuner can source the
     * channel.
     */
    PREFER_LIMITED("Prefer frequency-limited tuners"),

    /**
     * Only frequency-limited tuners are used for automatic allocation.  Unlimited tuners stay free for manual tuning
     * and are only used by channels that name them as the preferred tuner, or when no tuner has frequency limits.
     */
    LIMITED_ONLY("Frequency-limited tuners only");

    private final String mLabel;

    TunerAllocationMode(String label)
    {
        mLabel = label;
    }

    @Override
    public String toString()
    {
        return mLabel;
    }

    /**
     * Lookup the enum entry from the value.
     * @param value to match
     * @return matched value or (default) ANY if the value couldn't be matched.
     */
    public static TunerAllocationMode fromValue(String value)
    {
        try
        {
            return TunerAllocationMode.valueOf(value);
        }
        catch(Exception e)
        {
            //Do nothing
        }

        return ANY;
    }
}
