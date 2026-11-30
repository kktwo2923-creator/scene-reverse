// sub_326160 at 0x326160, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_326160()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(w0, x1, x2, x30);
            w0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = w0;
    x0 += 0x930;
    sub_30b8d0();
    w1 = *(uint64_t*)0x6e6600;
    if (w1 != 0) {
label_3261a8:
        x0 += 0x930;
        sub_30bda0();
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return w0;
    } else {
        x1 = *(uint64_t*)0x6bc938;
        if (x1 != 0) {
            x0 = &sub_326240;
            stack_18 = x0;
            w0 = stack_38;
            stack_20 = w0;
            x0 = sp + 0x18;
            sub_3699f0(x0);
            x0 = *(uint64_t*)0x6bc938;
            stack_10 = x0;
            x0 += 0x930;
            sub_30bda0();
            x0 = stack_10;
            __asm("cset x0, ne");
            x29 = stack_8;
            x30 = stack_0;
            return w0;
        } else {
            goto label_3261a8;
        }
    }
}

