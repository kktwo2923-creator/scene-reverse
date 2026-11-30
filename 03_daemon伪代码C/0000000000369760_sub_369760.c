// sub_369760 at 0x369760, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_369760()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x27 = 0x7f90;
        x17 = sp - x27;
        if (x17 < 0 /* unsigned */) {
label_3697b0:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
    x27 = 0x8010;
    x20 = sp - x27;
    x20 = xzr;
    __debugbreak();
    if (x17 <= x16 /* unsigned */) {
        goto label_3697b0;
    }
    x27 = 0x8010;
    x20 = sp - x27;
    x20 = xzr;
    __debugbreak();
}

