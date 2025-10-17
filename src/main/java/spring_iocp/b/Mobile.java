package spring_iocp.b;

public class Mobile {
	private Sim sim;

	public Mobile(Sim sim) {
		super();
		this.sim = sim;
	}

	public Sim getSim() {
		return sim;
	}

	void insert() {
		sim.use();
	}
}
