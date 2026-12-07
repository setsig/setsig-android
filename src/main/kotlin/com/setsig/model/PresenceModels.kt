package com.setsig.model

import com.google.gson.annotations.SerializedName

data class Coordinates(
    val latitude: Double,
    val longitude: Double,
    val accuracy: Double,
    val altitude: Double? = null
)

data class VisualProofPayload(
    @SerializedName("image_hash_sha256")
    val imageHashSha256: String,
    @SerializedName("storage_key")
    val storageKey: String,
    @SerializedName("captured_at")
    val capturedAt: String,
    @SerializedName("liveness_score")
    val livenessScore: Double? = null
)

data class ClientBinding(
    @SerializedName("client_token")
    val clientToken: String,
    @SerializedName("user_ref")
    val userRef: String = "",
    @SerializedName("user_identity_hash")
    val userIdentityHash: String = ""
)

data class ClientTelemetry(
    val latitude: Double,
    val longitude: Double,
    @SerializedName("accuracy_meters")
    val accuracyMeters: Double
)

data class ClientAttestation(
    val platform: String = "google_play_integrity",
    val token: String
)

data class VerifySessionRequest(
    @SerializedName("qr_payload")
    val qrPayload: String,
    @SerializedName("client_binding")
    val clientBinding: ClientBinding,
    val telemetry: ClientTelemetry,
    val attestation: ClientAttestation? = null,
    @SerializedName("visual_proof")
    val visualProof: VisualProofPayload? = null
)

data class VerificationStatus(
    @SerializedName("geofence_status")
    val geofenceStatus: String,
    @SerializedName("distance_meters")
    val distanceMeters: Double,
    @SerializedName("replay_attack_risk")
    val replayAttackRisk: String,
    @SerializedName("mock_location_detected")
    val mockLocationDetected: Boolean,
    @SerializedName("hardware_attestation")
    val hardwareAttestation: String,
    @SerializedName("visual_proof_verified")
    val visualProofVerified: Boolean
)

data class ProofData(
    val signature: String,
    @SerializedName("ntp_timestamp")
    val ntpTimestamp: String
)

data class VerifySessionResponse(
    @SerializedName("session_id")
    val sessionId: String,
    val status: String,
    val verification: VerificationStatus? = null,
    val proof: ProofData? = null
) {
    val distanceMeters: Double get() = verification?.distanceMeters ?: 0.0
    val verifiedAt: String get() = proof?.ntpTimestamp ?: ""
    val proofSignature: String? get() = proof?.signature
}

data class KioskTokenResponse(
    @SerializedName("token_id")
    val tokenId: String,
    @SerializedName("qr_payload")
    val qrPayload: String,
    @SerializedName("expires_at")
    val expiresAt: Long,
    @SerializedName("ttl_remaining")
    val ttlRemaining: Int
)

data class VerifyIntentResponse(
    @SerializedName("upload_url")
    val uploadUrl: String,
    @SerializedName("storage_key")
    val storageKey: String,
    @SerializedName("expires_in_seconds")
    val expiresInSeconds: Int
)

