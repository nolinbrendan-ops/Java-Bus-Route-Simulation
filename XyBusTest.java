
package hw1;
public class XyBusTest {
// A couple of overloaded routines to compare obtained and expected values
public static void cmp(String msg, int result, int expected) {
System.out.println(msg + " is: " + result + " expected: " + expected);
}
public static void cmp(String msg, String result, String expected) {
System.out.println(msg + " is: " + result + " expected: " + expected);
}
// Now the actual tests
public static void test1() {
System.out.println("In test 1:");
XyBus blue = new XyBus(32, 5,
"Alpha@@@Bravo@@@Charlie@Echo@@@@Golf@@@@");
cmp("NumStopsMade", blue.getNumStopsMade(), 0);
blue.makeStop(0, 0);
cmp("NumStopsMade", blue.getNumStopsMade(), 1);
blue.makeStop(0, 0);
cmp("NumStopsMade", blue.getNumStopsMade(), 2);
blue.makeStop(0, 0);
cmp("NumStopsMade", blue.getNumStopsMade(), 3);
blue.makeStop(0, 0);
cmp("NumStopsMade", blue.getNumStopsMade(), 4);
blue.makeStop(0, 0);
cmp("NumStopsMade", blue.getNumStopsMade(), 5);
}
public static void test2() {
System.out.println("In test 2:");
XyBus red = new XyBus(32, 3, "Alpha@@@Bravo@@@Charlie@");
cmp("LoopingStopNumber", red.getLoopingStopNumber(), 0);
red.makeStop(0, 0);
cmp("LoopingStopNumber", red.getLoopingStopNumber(), 1);
red.makeStop(0, 0);
cmp("LoopingStopNumber", red.getLoopingStopNumber(), 2);
red.makeStop(0, 0);
cmp("LoopingStopNumber", red.getLoopingStopNumber(), 0);
red.makeStop(0, 0);
cmp("LoopingStopNumber", red.getLoopingStopNumber(), 1);
red.makeStop(0, 0);
cmp("LoopingStopNumber", red.getLoopingStopNumber(), 2);
red.makeStop(0, 0);
cmp("LoopingStopNumber", red.getLoopingStopNumber(), 0);
}
public static void test3() {
System.out.println("In test 3:");
XyBus red = new XyBus(32, 3, "Alpha@@@Bravo@@@Charlie@");
cmp("LoopingStopName", red.getLoopingStopName(), "Alpha");
red.makeStop(0, 0);
cmp("LoopingStopName", red.getLoopingStopName(), "Bravo");
red.makeStop(0, 0);
cmp("LoopingStopName", red.getLoopingStopName(), "Charlie");
red.makeStop(0, 0);
cmp("LoopingStopName", red.getLoopingStopName(), "Alpha");
red.makeStop(0, 0);
cmp("LoopingStopName", red.getLoopingStopName(), "Bravo");
red.makeStop(0, 0);
cmp("LoopingStopName", red.getLoopingStopName(), "Charlie");
}
public static void test4() {
System.out.println("In test 4:");
XyBus blue = new XyBus(32, 5,
"Alpha@@@Bravo@@@Charlie@Echo@@@@Golf@@@@");
cmp("NumPassengers", blue.getNumPassengers(), 0);
cmp("NumStranded", blue.getNumStranded(), 0);
blue.makeStop(0, 16);
cmp("NumPassengers", blue.getNumPassengers(), 16);
cmp("NumStranded", blue.getNumStranded(), 0);
blue.makeStop(0, 10);
cmp("NumPassengers", blue.getNumPassengers(), 26);
cmp("NumStranded", blue.getNumStranded(), 0);
blue.makeStop(0, 10);
cmp("NumPassengers", blue.getNumPassengers(), 32);
cmp("NumStranded", blue.getNumStranded(), 4);
blue.makeStop(0, 10);
cmp("NumPassengers", blue.getNumPassengers(), 32);
cmp("NumStranded", blue.getNumStranded(), 14);
}
public static void test5() {
System.out.println("In test 5:");
XyBus blue = new XyBus(32, 5,
"Alpha@@@Bravo@@@Charlie@Echo@@@@Golf@@@@");
blue.makeStop(0, 32);
cmp("NumPassengers", blue.getNumPassengers(), 32);
cmp("NumViolations", blue.getNumViolations(), 0);
blue.makeStop(22, 0);
cmp("NumPassengers", blue.getNumPassengers(), 10);
cmp("NumViolations", blue.getNumViolations(), 0);
blue.makeStop(18, 0);
cmp("NumPassengers", blue.getNumPassengers(), 0);
cmp("NumViolations", blue.getNumViolations(), 8);
blue.makeStop(4, 10);
cmp("NumPassengers", blue.getNumPassengers(), 10);
cmp("NumViolations", blue.getNumViolations(), 12);
}
public static void test6() {
System.out.println("In test 6:");
XyBus blue = new XyBus(32, 5,
"Alpha@@@Bravo@@@Charlie@Echo@@@@Golf@@@@");
blue.makeStop(0, 32);
cmp("NumPassengers", blue.getNumPassengers(), 32);
cmp("NumPassengersTotal", blue.getNumPassengersTotal(), 32);
cmp("NumStranded", blue.getNumStranded(), 0);
cmp("NumViolations", blue.getNumViolations(), 0);
blue.makeStop(22, 22);
cmp("NumPassengers", blue.getNumPassengers(), 32);
cmp("NumPassengersTotal", blue.getNumPassengersTotal(), 54);
cmp("NumStranded", blue.getNumStranded(), 0);
cmp("NumViolations", blue.getNumViolations(), 0);
blue.makeStop(44, 44);
cmp("NumPassengers", blue.getNumPassengers(), 32);
cmp("NumPassengersTotal", blue.getNumPassengersTotal(), 86);
cmp("NumStranded", blue.getNumStranded(), 12);
cmp("NumViolations", blue.getNumViolations(), 12);
blue.makeStop(4, 10);
cmp("NumPassengers", blue.getNumPassengers(), 32);
cmp("NumPassengersTotal", blue.getNumPassengersTotal(), 90);
cmp("NumStranded", blue.getNumStranded(), 18);
cmp("NumViolations", blue.getNumViolations(), 12);
blue.makeStop(10, 4);
cmp("NumPassengers", blue.getNumPassengers(), 26);
cmp("NumPassengersTotal", blue.getNumPassengersTotal(), 94);
cmp("NumStranded", blue.getNumStranded(), 18);
cmp("NumViolations", blue.getNumViolations(), 12);
}
public static void test7() {
System.out.println("In test 7:");
XyBus blue = new XyBus(32, 5,
"Alpha@@@Bravo@@@Charlie@Echo@@@@Golf@@@@");
blue.makeStop(0, 32);
cmp("NumPassengers", blue.getNumPassengers(), 32);
cmp("NumStranded", blue.getNumStranded(), 0);
cmp("NumViolations", blue.getNumViolations(), 0);
blue.makeStop(16, 0);
cmp("NumPassengers", blue.getNumPassengers(), 16);
cmp("NumStranded", blue.getNumStranded(), 0);
cmp("NumViolations", blue.getNumViolations(), 0);
blue.makeStopAndTurnServiceOff(8, 0);
cmp("NumPassengers", blue.getNumPassengers(), 0);
cmp("NumStranded", blue.getNumStranded(), 8);
cmp("NumViolations", blue.getNumViolations(), 0);
blue.makeStop(0, 14);
cmp("NumPassengers", blue.getNumPassengers(), 0);
cmp("NumStranded", blue.getNumStranded(), 22);
cmp("NumViolations", blue.getNumViolations(), 0);
blue.makeStopAndTurnServiceOn(10, 4);
cmp("NumPassengers", blue.getNumPassengers(), 4);
cmp("NumStranded", blue.getNumStranded(), 22);
cmp("NumViolations", blue.getNumViolations(), 10);
}
public static void test8() {
System.out.println("In test 8:");
XyBus red = new XyBus(32, 4, "Alpha@@@Bravo@@@Charlie@Delta@@@");
cmp("NumStopsMade", red.getNumStopsMade(), 0);
cmp("BackingStopNumber", red.getBackingStopNumber(), 0);
red.makeStop(0, 0);
cmp("NumStopsMade", red.getNumStopsMade(), 1);
cmp("BackingStopNumber", red.getBackingStopNumber(), 1);
red.makeStop(0, 0);
cmp("NumStopsMade", red.getNumStopsMade(), 2);
cmp("BackingStopNumber", red.getBackingStopNumber(), 2);
red.makeStop(0, 0);
cmp("NumStopsMade", red.getNumStopsMade(), 3);
cmp("BackingStopNumber", red.getBackingStopNumber(), 3);
red.makeStop(0, 0);
cmp("NumStopsMade", red.getNumStopsMade(), 4);
cmp("BackingStopNumber", red.getBackingStopNumber(), 2);
red.makeStop(0, 0);
cmp("NumStopsMade", red.getNumStopsMade(), 5);
cmp("BackingStopNumber", red.getBackingStopNumber(), 1);
red.makeStop(0, 0);
cmp("NumStopsMade", red.getNumStopsMade(), 6);
cmp("BackingStopNumber", red.getBackingStopNumber(), 0);
red.makeStop(0, 0);
cmp("NumStopsMade", red.getNumStopsMade(), 7);
cmp("BackingStopNumber", red.getBackingStopNumber(), 1);
red.makeStop(0, 0);
cmp("NumStopsMade", red.getNumStopsMade(), 8);
cmp("BackingStopNumber", red.getBackingStopNumber(), 2);
}
public static void main(String[] args) {
test1();
test2();
test3();
test4();
test5();
test6();
test7();
test8();
}
}
