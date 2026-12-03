import react, { reactCompilerPreset } from '@vitejs/plugin-react';
import babel from '@rolldown/plugin-babel';
import { defineConfig, loadEnv } from 'vite';

import svgr from 'vite-plugin-svgr';

// https://vite.dev/config/
export default defineConfig(({ mode }) => {
    const env = loadEnv(mode, process.cwd(), '');

    return {
        plugins: [
            react(),
            babel({ presets: [reactCompilerPreset()] }),
            svgr(),
        ],
        server: {
            proxy: {
                '/api': env.VITE_API_URL,
            },
        },
    };
});
