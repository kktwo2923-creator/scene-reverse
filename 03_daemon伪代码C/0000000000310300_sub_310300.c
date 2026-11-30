// sub_310300 at 0x310300, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_310300()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_10 = xzr;
    x0 = &sub_3103c0;
    x1 = sp + 16;
    stack_18[0] = x0; stack_18[1] = x1;
    x0 = sp + 0x18;
    sub_3699f0(x0);
    x0 = xzr;
    while (true) {
        if (x0 < 0x88) {
            x1 = stack_10;
            x27 = *(void*)(x1);
            x1 += 0x30;
            x2 += 0xae0;
            *(void*)(x1 + (x0 << 3)) = x2;
            x0 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    x0 = *(uint64_t*)0x698468;
    if (x0 != 0) {
        if (x0 != 1) {
            x0 = sub_30e1d0();
            __asm("sxtw x1, w0");
        } else {
            x1 = xzr;
        }
    } else {
        x1 = 0x7fffffffffffffff;
    }
    x2 = stack_10;
    *(void*)(x2) = x1;
    x0 = stack_10;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

