// sub_337d50 at 0x337d50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_337d50()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_337d7c:
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            stack_20 = x30;
            stack_8 = x29;
            sub_365130("", 0x20);
            goto label_337d7c;
        }
    }
}

