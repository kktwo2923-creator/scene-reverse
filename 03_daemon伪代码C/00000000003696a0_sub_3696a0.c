// sub_3696a0 at 0x3696a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3696a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x27 = 0x1f90;
        x17 = sp - x27;
        if (x17 < 0 /* unsigned */) {
label_3696f0:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x27 = 0x2010;
    x20 = sp - x27;
    x20 = xzr;
    __debugbreak();
    if (x17 <= x16 /* unsigned */) {
        goto label_3696f0;
    }
    x27 = 0x2010;
    x20 = sp - x27;
    x20 = xzr;
    __debugbreak();
}

