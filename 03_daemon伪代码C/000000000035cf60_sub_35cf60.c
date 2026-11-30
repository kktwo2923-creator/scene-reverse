// sub_35cf60 at 0x35cf60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_35cf60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_35cfd0:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_35cf9c:
    x1 -= 1;
    x2 = xzr - x1;
    __asm("asr x2, x2, #0x3f");
    x2 &= 1;
    x0 += x2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_20 = x0;
    sub_35d4e0(x0, *(void*)(x0 + 0x28));
    sub_2f2130();
    x2 = stack_20;
    w2 = *(void*)(x2 + 0x14);
    if (((w2 >> 1) & 1) == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x1 < 1 /* unsigned */) {
            sub_36bea0();
            goto label_35cfd0;
        } else {
            goto label_35cf9c;
        }
    }
}

