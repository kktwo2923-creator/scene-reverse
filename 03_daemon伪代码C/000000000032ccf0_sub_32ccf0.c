// sub_32ccf0 at 0x32ccf0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32ccf0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0 + 8);
    if (x2 == 0) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x1 != 1) {
            sub_32cda0();
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            __asm("rbit x3, x2");
            __asm("clz x3, x3");
            x4 = *(void*)(x0 + 16);
            __asm("lsr x4, x4, x3");
            x5 = 1;
            __asm("lsl x5, x5, x3");
            __asm("bic x2, x2, x5");
            *(void*)(x0 + 8) = x2;
            x2 = *(void*)(x0 + 16);
            __asm("bic x2, x2, x5");
            *(void*)(x0 + 16) = x2;
            x2 = *(void*)(x0);
            x0 = x2 + (x3 << 13);
            __asm("ubfiz x1, x4, #0xd, #0x1");
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

