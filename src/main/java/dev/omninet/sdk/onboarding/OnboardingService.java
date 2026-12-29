package dev.omninet.sdk.onboarding;

import dev.omninet.sdk.OmninetClient;
import dev.omninet.sdk.onboarding.model.*;

public final class OnboardingService {

    private final OmninetClient client;

    public OnboardingService(OmninetClient client) {
        this.client = client;
    }

    public PartnerOfferGetResponse partnerOfferGet(PartnerOfferGetRequest request) {
        request.validate();
        return client.post("/v1/partner/offer/get", request, PartnerOfferGetResponse.class);
    }

    public PartnerOnboardingCreateResponse partnerOnboardingCreate(PartnerOnboardingCreateRequest request) {
        request.validate();
        return client.post("/v1/partner/onboarding/create", request, PartnerOnboardingCreateResponse.class);
    }

    public PartnerRequestStatusListResponse partnerRequestStatusList(
            PartnerRequestStatusListRequest request) {
        request.validate();
        return client.post("/v1/partner/request/status/list", request,
                PartnerRequestStatusListResponse.class);
    }

    public PartnerCredentialsGetResponse partnerCredentialsCreate(PartnerCredentialsGetRequest request) {
        request.validate();
        return client.post("/v1/partner/credentials/create", request, PartnerCredentialsGetResponse.class);
    }

    public PartnerCabinetCreateResponse partnerCabinetCreate(PartnerCabinetCreateRequest request) {
        request.validate();
        return client.post("/v1/partner/cabinet/create", request, PartnerCabinetCreateResponse.class);
    }

}
