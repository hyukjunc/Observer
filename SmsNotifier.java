package observer;

public final class SmsNotifier implements RoomObserver {
    private final String number;

    public SmsNotifier(String number) {
        this.number = number;
    }

    @Override
    public void onEvent(RoomEvent e) {
        String body = switch (e.type()) {
            case Reserved -> 
                " 방 %s 예약됨, 이용 요금 시간 당 %f 원".formatted(
                    number, e.room().roomID(), e.room().baseRatePerHour());
            case Canceled -> 
                " 방 %s 취소됨, 이용 요금 시간 당 %f 원".formatted(
                    number, e.room().roomID(), e.room().baseRatePerHour());
        };
        System.out.println(body);
    }
}
