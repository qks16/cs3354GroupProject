package edu.txst.project;

public class StepCounter {
	private int steps;

	public int getSteps() {
		return steps;
	}

	public void increaseSteps() {
		steps++;
	}

	public void resetSteps() {
		steps = 0;
	}

	public void setStepCounter() {
		steps = 0;
	}
}
