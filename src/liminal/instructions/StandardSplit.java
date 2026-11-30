package liminal.instructions;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class StandardSplit {

  private StandardSplit() {
  }

  public static final String COMBAT_TITLE = "Standard Combat";
  public static final String LOGISTICS_TITLE = "Standard Logistics";

  public static final Set<String> LOGISTICS = Collections.unmodifiableSet(new HashSet<String>(
      Arrays.asList("insulated_engines", "salvage_gantry", "ground_attack")));

  public static boolean isLogistics(String name) {
    return LOGISTICS.contains(name);
  }

  public static String title(String name) {
    return isLogistics(name) ? LOGISTICS_TITLE : COMBAT_TITLE;
  }
}
