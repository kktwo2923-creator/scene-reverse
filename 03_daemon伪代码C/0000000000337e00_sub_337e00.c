// sub_337e00 at 0x337e00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_337e00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_337e3c:
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            stack_20 = x30;
            stack_8 = x29;
            x2 = *(void*)(x26 + 8);
            x2 = *(void*)(x2 + 0x30);
            x3 = 2;
            sub_365130("", 15, x2, w3);
            goto label_337e3c;
        }
    }
}

