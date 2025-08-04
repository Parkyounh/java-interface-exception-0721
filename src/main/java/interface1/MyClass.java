package interface1;

public class MyClass {
	RemoteControl rc= new Television();
	
	MyClass(){};

	public MyClass(RemoteControl rc) {
		super();
		this.rc = rc;
		rc.turnOn();
		rc.setVolumme(5);
	}
	void methodA() {
		rc.turnOn();
		rc.setVolumme(5);
	}
	void methodB(RemoteControl rc) {
		rc.turnOn();
		rc.setVolumme(5);
	}
    	
}

