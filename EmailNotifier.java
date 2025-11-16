package observer;
import options.decorator.Room;

public final class EmailNotifier implements RoomObserver {
    private final String emailAddress;

    public EmailNotifier(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public void onEvent(RoomEvent e) {
        String subject = "[호텔] 예약 현황 업데이트";
        String body = switch (e.type()) {
            case Reserved -> 
                "방 %s (%s) 이 예약 되었습니다.".formatted(
                    e.room().roomID(), e.room().capacity());
            case Canceled -> 
                "방 %s (%s) 이 취소 되었습니다.".formatted(
                    e.room().roomID(), e.room().capacity());
        };

        System.out.printf("[Email to %s] Subject: %s%n%s%n", emailAddress, subject, body);
    }
}
