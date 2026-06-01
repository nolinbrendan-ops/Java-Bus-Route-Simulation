package hw1;

/**
 * a class that is a simulation of a bus traveling to a specific route with
 * named stops it is engineered to handle looping, backing stop numbering,
 * passengers, and service on/off
 * 
 * @author BrendanNolin
 */
public class XyBus {
	/**
	 * How many stops have been made currently
	 */
	private int numStopsMade;
	/**
	 * Number of max seats that were on the bus
	 */
	private int numSeats;
	/**
	 * Number of stops on the route.
	 */
	private int numStopsOnRoute;
	/**
	 * Encoded string with stop names, with @ symbols
	 */
	private String namesOfStops;
	/**
	 * Current number of passengers boarded.
	 */
	private int numPassengers;
	/**
	 * total number of passengers that have boarded
	 */
	private int numPassengersTotal;
	/**
	 * Where too many passengers wanted off.
	 */
	private int numViolations;
	/**
	 * Number of passengers that couldn't board.
	 */
	private int numStranded;
	/**
	 * Service mode (1 = in service, 0 = not in service).
	 */
	private int serviceMode;

	/**
	 * creates a new XyBus with given number of seats, stops and, names of stops.
	 * 
	 * @param numSeats
	 * @param numStopsOnRoute
	 * @param namesOfStops
	 */
	public XyBus(int numSeats, int numStopsOnRoute, String namesOfStops) {
		numStopsMade = 0;
		numPassengers = 0;
		numPassengersTotal = 0;
		numViolations = 0;
		numStranded = 0;
		serviceMode = 1;
		this.numSeats = numSeats;
		this.numStopsOnRoute = numStopsOnRoute;
		this.namesOfStops = namesOfStops;
	}

	/**
	 * Makes a stop while bus is in service mode then lets passengers attempt to get
	 * on
	 * 
	 * @param wantOff
	 * @param wantOn
	 */
	public void makeStop(int wantOff, int wantOn) {
		numStopsMade++;

		// getting off the bus(allowed to get off bus even when not in service)

		int actualOff = Math.min(wantOff, numPassengers);
		int violation = Math.max(0, wantOff - numPassengers);

		numPassengers -= actualOff;
		numViolations += violation;

		// getting on the bus(only if service is on)
	      int emptySeats = numSeats - numPassengers;
	        int actualOn = serviceMode * Math.min(wantOn, emptySeats);
	        int stranded = serviceMode * Math.max(0, wantOn - emptySeats) + (1 - serviceMode) * wantOn;
		numPassengers += actualOn;
		numPassengersTotal += actualOn;
		numStranded += stranded;
	}

	/**
	 * makes a stop then turns service off
	 * 
	 * @param wantOff
	 * @param wantOn
	 */

	public void makeStopAndTurnServiceOff(int wantOff, int wantOn) {
	    numStopsMade++;

	    // Passengers try to get off
	    int actualOff = Math.min(wantOff, numPassengers);
	    int violation = Math.max(0, wantOff - numPassengers);
	    numPassengers -= actualOff;
	    numViolations += violation;

	    // Now bus is out of service nobody can board
	    numStranded += wantOn;

	    // All remaining passengers on bus are also stranded
	    
	    numStranded += numPassengers;
	    numPassengers = 0;
	    serviceMode = 0;
	}



	/**
	 * makes a stop then turns service on all want offs are counted as a violation
	 * as the bus is empty
	 * 
	 * @param wantOff
	 * @param wantOn
	 */
	public void makeStopAndTurnServiceOn(int wantOff, int wantOn) {
		numStopsMade++;

		numViolations += wantOff;

		// Now boarding allowed again
		int emptySeats = numSeats - numPassengers;
		int actualOn = Math.min(wantOn, emptySeats);
		int strandedOn = Math.max(0, wantOn - emptySeats);

		numPassengers += actualOn;
		numPassengersTotal += actualOn;
		numStranded += strandedOn;

		serviceMode = 1; // flip into on mode
	}

	/**
	 * 
	 * @return current number of passengers on the bus
	 */
	public int getNumPassengers() {
		return numPassengers;
	}

	/**
	 * 
	 * @return the total number of passengers that have boarded
	 */
	public int getNumPassengersTotal() {
		return numPassengersTotal;
	}

	/**
	 * 
	 * @return the total number of stops made so far
	 */

	public int getNumStopsMade() {
		return numStopsMade;
	}

	/**
	 * 
	 * @return total number of stranded passengers
	 */
	public int getNumStranded() {
		return numStranded;
	}

	/**
	 * 
	 * @return total number of violations
	 */
	public int getNumViolations() {
		return numViolations;
	}

	/**
	 * returns stop name with padding removed
	 * 
	 * @param stopNumber
	 * @return stop name without @ symbol
	 */
	public String stopNumberToName(int stopNumber) {
		int width = namesOfStops.length() / numStopsOnRoute;
		String raw = namesOfStops.substring(stopNumber * width, (stopNumber + 1) * width);
		return raw.replaceAll("@+$", "");
	}

	/**
	 * the most recent stop number in mode that loops
	 * 
	 * @return
	 */

	public int getLoopingStopNumber() {
		return numStopsMade % numStopsOnRoute;

	}

	/**
	 * 
	 * @return the most recent stop number in the looping mode
	 */
	public String getLoopingStopName() {
		int stopNum = getLoopingStopNumber();
		return stopNumberToName(stopNum);
	}

	/**
	 * 
	 * @return the most recent stop number in backing mode
	 */
	public int getBackingStopNumber() {
		int cycleLength = 2 * (numStopsOnRoute - 1);
		int pos = numStopsMade % cycleLength;
		return Math.min(pos, cycleLength - pos);
	}

	/**
	 * 
	 * @return the most recent stop name in backing mode
	 */

	public String getBackingStopName() {
		int stopNum = getBackingStopNumber();
		return stopNumberToName(stopNum);

	}
}
