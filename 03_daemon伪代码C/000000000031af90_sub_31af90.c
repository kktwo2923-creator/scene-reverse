// sub_31af90 at 0x31af90, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31af90()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    if (x1 > (x4 << 18) /* unsigned */) {
        __asm("lsl x5, x4, #0x12");
        x0 += (x4 << 18);
        x5 += 0x40000;
        x6 = x1 - (x4 << 18);
        x2 += (x4 << 12);
        x5 = 0x40000;
        __asm("csel x1, x6, x5, lo");
        sub_31d1f0(x0, x1, x2, x3, xzr);
        x0 = stack_30;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

