import js from '@eslint/js';
import globals from 'globals';
import reactHooks from 'eslint-plugin-react-hooks';
import { reactRefresh } from 'eslint-plugin-react-refresh';
import stylistic from '@stylistic/eslint-plugin';
import tseslint from 'typescript-eslint';
import { defineConfig, globalIgnores } from 'eslint/config';

export default defineConfig([
    globalIgnores(['dist']),

    {
        files: ['**/*.{js,mjs,cjs,ts,tsx}'],

        extends: [
            js.configs.recommended,
            ...tseslint.configs.recommended,
            reactHooks.configs.flat.recommended,
            reactRefresh.configs.vite(),
            stylistic.configs.customize({
                'indent': 4,
                '@stylistic/quotes': ['error', 'single', {
                    avoidEscape: true,
                    allowTemplateLiterals: 'always',
                }],
                'semi': true,
                'jsx': false,
                'blockSpacing': true,
            }),
        ],

        languageOptions: {
            globals: {
                ...globals.browser,
                ...globals.node,
                cheet: 'readonly',
            },
        },

        rules: {
            'camelcase': ['warn', {
                properties: 'always',
                ignoreDestructuring: false,
                ignoreImports: true,
            }],

            '@stylistic/arrow-parens': ['error', 'as-needed', {
                requireForBlockBody: false,
            }],

            '@stylistic/quotes': ['error', 'single', {
                avoidEscape: true,
                allowTemplateLiterals: true,
            }],
        },
    },
]);
