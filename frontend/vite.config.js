import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";

export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      "/api": "https://469d8af2-7904-4a77-97aa-0e31dd3e1ee6.mock.pstmn.io",
    },
  },
});
