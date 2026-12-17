package men.groupiron;

import lombok.Getter;

/**
 * Total account playtime, in seconds, converted from the game's own
 * account-summary playtime varc (minutes). This is the same total shown in
 * the Character Summary panel and by Hans in Lumbridge, and it includes time
 * played on mobile and other clients. The varc only refreshes at login, so
 * this value changes at most once per session.
 */
public class PlayTimeState implements ConsumableState {
    /** The account-summary playtime varc is reported in minutes. */
    private static final long SECONDS_PER_MINUTE = 60L;

    @Getter
    private final long playtimeSeconds;
    @Getter
    private transient final String playerName;

    PlayTimeState(String playerName, int minutes) {
        this.playerName = playerName;
        playtimeSeconds = minutes * SECONDS_PER_MINUTE;
    }

    @Override
    public Object get() {
        return playtimeSeconds;
    }

    @Override
    public String whoOwnsThis() {
        return playerName;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (!(o instanceof PlayTimeState)) return false;

        return playtimeSeconds == ((PlayTimeState) o).playtimeSeconds;
    }

    @Override
    public String toString() {
        return String.format("{ playtimeSeconds: %d }", playtimeSeconds);
    }
}