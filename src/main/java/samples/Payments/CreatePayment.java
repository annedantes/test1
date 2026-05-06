package samples.Payments.Payments;

import Api.PaymentsApi;
import Invokers.ApiClient;
import Invokers.ApiException;
import Model.Ptsv2paymentsClientReferenceInformation;
import Model.Ptsv2paymentsOrderInformation;
import Model.Ptsv2paymentsOrderInformationAmountDetails;
import Model.Ptsv2paymentsPaymentInformation;
import Model.Ptsv2paymentsPaymentInformationCard;
import Model.PtsV2PaymentsPost201Response;
import Model.CreatePaymentRequest;
import java.util.Properties;

public class CreatePayment {
    public static void main(String[] args) throws Exception {
        run();
    }

    public static void run() throws Exception {
        // 1. Setup Request Information
        Ptsv2paymentsClientReferenceInformation clientRef = new Ptsv2paymentsClientReferenceInformation();
        clientRef.code("test_payment_123");

        // 2. Setup Payment Information (Card Details)
        Ptsv2paymentsPaymentInformationCard card = new Ptsv2paymentsPaymentInformationCard();
        card.number("411111111111111");
        card.expirationMonth("12");
        card.expirationYear("2030");
        card.cvv("123");

        Ptsv2paymentsPaymentInformation paymentInfo = new Ptsv2paymentsPaymentInformation();
        paymentInfo.card(card);

        // 3. Setup Order Information (Amount)
        Ptsv2paymentsOrderInformationAmountDetails amount = new Ptsv2paymentsOrderInformationAmountDetails();
        amount.totalAmount("100.00");
        amount.currency("USD");

        Ptsv2paymentsOrderInformation orderInfo = new Ptsv2paymentsOrderInformation();
        orderInfo.amountDetails(amount);

        // 4. Assemble the Request
        CreatePaymentRequest request = new CreatePaymentRequest();
        request.clientReferenceInformation(clientRef);
        request.paymentInformation(paymentInfo);
        request.orderInformation(orderInfo);

        try {
            // 5. Execute the Call
            Properties merchantProps = samples.Configuration.getMerchantProperties();
            ApiClient apiClient = new ApiClient();
            apiClient.merchantConfig = new Invokers.MerchantConfig(merchantProps);
            
            PaymentsApi apiInstance = new PaymentsApi(apiClient);
            PtsV2PaymentsPost201Response result = apiInstance.createPayment(request);

            // 6. Output the REQUEST ID
            System.out.println("-------------------------------------------------");
            System.out.println("Status: " + result.getStatus());
            System.out.println("Transaction ID (Request ID): " + result.getId());
            System.out.println("-------------------------------------------------");

        } catch (ApiException e) {
            System.out.println("Exception when calling PaymentsApi: " + e.getResponseBody());
        }
    }
}
