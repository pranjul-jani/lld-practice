package airportbenefits.entity;

import java.util.HashSet;
import java.util.Set;

public class Airport {
    private final String code;
    private final String city;
    private final int rewardPercentage;
    private final double maxAmount;
    private Set<Terminal> terminalSet;

    public Airport(String code, String city, int rewardPercentage, double maxAmount, Set<Terminal> terminalSet) {
        this.code = code;
        this.city = city;
        this.rewardPercentage = rewardPercentage;
        this.maxAmount = maxAmount;
        this.terminalSet = terminalSet;
    }

    public String getCity() {
        return city;
    }

    public String getCode() {
        return code;
    }

    public int getRewardPercentage() {
        return rewardPercentage;
    }

    public double getMaxAmount() {
        return maxAmount;
    }

    public Set<Terminal> getTerminalSet() {
        return terminalSet;
    }

    public void setTerminalSet(Set<Terminal> terminalSet) {
        this.terminalSet = terminalSet;
    }
}
