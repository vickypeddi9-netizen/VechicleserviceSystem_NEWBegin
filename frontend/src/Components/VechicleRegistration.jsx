import { useState } from "react";

const initialForm = {
    vehicleType: "",
    registrationNumber: "",
    brand: "",
    model: "",
};

function getErrorMessage(body, response) {
    if (body && typeof body === "object") {
        const message = body.message || body.error || body.detail;
        if (typeof message === "string" && message.trim()) {
            return message;
        }
    }

    if (typeof body === "string" && body.trim()) {
        return body;
    }

    return `Registration failed (${response.status}${response.statusText ? ` ${response.statusText}` : ""}).`;
}

export function VechicleRegistration() {
    const [form, setForm] = useState(initialForm);
    const [isSubmitting, setIsSubmitting] = useState(false);
    const [feedback, setFeedback] = useState(null);

    const handleChange = (event) => {
        const { name, value } = event.target;
        setForm((currentForm) => ({ ...currentForm, [name]: value }));
        setFeedback(null);
    };

    const registerVehicle = async (event) => {
        event.preventDefault();
        setFeedback(null);

        const vehicle = Object.fromEntries(
            Object.entries(form).map(([field, value]) => [field, value.trim()]),
        );

        if (Object.values(vehicle).some((value) => !value)) {
            setFeedback({ type: "error", text: "Complete all fields before registering." });
            return;
        }

        setIsSubmitting(true);

        try {
            const response = await fetch("/api/vehicles", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(vehicle),
            });

            const responseText = await response.text();
            let responseBody = null;
            if (responseText) {
                try {
                    responseBody = JSON.parse(responseText);
                } catch {
                    responseBody = responseText;
                }
            }

            if (!response.ok) {
                throw new Error(getErrorMessage(responseBody, response));
            }

            setForm(initialForm);
            setFeedback({ type: "success", text: "Vehicle registered successfully." });
        } catch (error) {
            setFeedback({
                type: "error",
                text: error instanceof Error
                    ? error.message
                    : "Could not register the vehicle. Please try again.",
            });
        } finally {
            setIsSubmitting(false);
        }
    };

    return (
        <div className="registration-card">
            <p className="eyebrow">VEHICLE SERVICES</p>
            <h2>Vehicle registration</h2>
            <form className="registration-form" onSubmit={registerVehicle}>
                <label>
                    Vehicle Type
                    <input
                        name="vehicleType"
                        type="text"
                        value={form.vehicleType}
                        onChange={handleChange}
                        required
                    />
                </label>
                <label>
                    Registration Number
                    <input
                        name="registrationNumber"
                        type="text"
                        value={form.registrationNumber}
                        onChange={handleChange}
                        required
                    />
                </label>
                <label>
                    Brand
                    <input name="brand" type="text" value={form.brand} onChange={handleChange} required />
                </label>
                <label>
                    Model
                    <input name="model" type="text" value={form.model} onChange={handleChange} required />
                </label>
                {feedback && (
                    <p className={`form-feedback ${feedback.type}`} role={feedback.type === "error" ? "alert" : "status"}>
                        {feedback.text}
                    </p>
                )}
                <button type="submit" disabled={isSubmitting}>
                    {isSubmitting ? "Registering..." : "Register Vehicle"}
                </button>
            </form>
        </div>
    );
}
