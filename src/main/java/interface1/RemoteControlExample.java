package interface1;

public class RemoteControlExample {
	public static void main(String[] args) {
		RemoteControl rc;
//		rc = new Television();
//		rc.setVolumme(5);
//		rc = new Audio();
//		rc.setVolumme(5);
		
		rc = new RemoteControl() { //익명의 구현 객체 생성
			int volume;
			
			@Override
			public void turnOn() {
				System.out.println("Video를 켭니다");
				
			}

			@Override
			public void turnOff() {
				System.out.println("Video를 끕니다.");
				
			}

			@Override
			public void setVolumme(int volume) {
				if(volume>RemoteControl.MAX_VOLUME) {
					this.volume = RemoteControl.MAX_VOLUME;
				}else if(volume<RemoteControl.MIN_VOLUME) {
					this.volume = RemoteControl.MIN_VOLUME;
				}else {
					this.volume = volume;
				}
				System.out.println("현재 Video 볼륨 "+this.volume);
			}
		};
		
	}
}
