package studyguide.moduleexample;

import java.util.concurrent.Flow;
import java.util.concurrent.SubmissionPublisher;

/**
 * Optional JDK 9+ example.
 *
 * Modules were introduced in JDK 9 through module-info.java.
 * Reactive streams are represented by java.util.concurrent.Flow.
 */
public class ModuleDemo {
    public static void main(String[] args) throws Exception {
        SubmissionPublisher<String> publisher = new SubmissionPublisher<String>();

        publisher.subscribe(new Flow.Subscriber<String>() {
            private Flow.Subscription subscription;

            @Override
            public void onSubscribe(Flow.Subscription subscription) {
                this.subscription = subscription;
                subscription.request(1);
            }

            @Override
            public void onNext(String item) {
                System.out.println("Reactive item: " + item);
                subscription.request(1);
            }

            @Override
            public void onError(Throwable throwable) {
                throwable.printStackTrace();
            }

            @Override
            public void onComplete() {
                System.out.println("Reactive stream complete");
            }
        });

        publisher.submit("JDK 9 module + reactive stream");
        publisher.close();
        Thread.sleep(200);
    }
}

