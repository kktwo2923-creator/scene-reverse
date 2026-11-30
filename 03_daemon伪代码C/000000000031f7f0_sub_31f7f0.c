// sub_31f7f0 at 0x31f7f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31f7f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0xa90;
        if (x17 <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    x20 = sp - 0xb10;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    x3 = sp + 0x60;
    x4 += 0xbe0;
    x24 = 0x2a;
    while (true) {
        0 = *(void*)(x4)[0]; 0 = *(void*)(x4)[1];
        *(void*)(x3)[0] = 0; *(void*)(x3)[1] = 0;
        0 = *(void*)(x4)[0]; 0 = *(void*)(x4)[1];
        *(void*)(x3)[0] = 0; *(void*)(x3)[1] = 0;
        x24 -= 1;
        if (x24 == 0) break;
    }
    0 = *(void*)(x4)[0]; 0 = *(void*)(x4)[1];
    *(void*)(x3)[0] = 0; *(void*)(x3)[1] = 0;
    x3 = sp + 0x60;
    x0 = xzr;
    while (true) {
        if (x0 < 0x44) {
            x4 = *(void*)(x3)[0]; x5 = *(void*)(x3)[1];
            x6 = *(void*)(x3 + 16)[0]; x7 = *(void*)(x3 + 16)[1];
            x8 = *(void*)(x3 + 0x20);
            stack_30[0] = x4; stack_30[1] = x5;
            stack_40[0] = x6; stack_40[1] = x7;
            stack_50 = x8;
            x3 += 0x28;
            x0 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    x3 = sp + 0x60;
    x4 += 0xbe0;
    x24 = 0x2a;
    while (true) {
        0 = *(void*)(x4)[0]; 0 = *(void*)(x4)[1];
        *(void*)(x3)[0] = 0; *(void*)(x3)[1] = 0;
        0 = *(void*)(x4)[0]; 0 = *(void*)(x4)[1];
        *(void*)(x3)[0] = 0; *(void*)(x3)[1] = 0;
        x24 -= 1;
        if (x24 == 0) break;
    }
    0 = *(void*)(x4)[0]; 0 = *(void*)(x4)[1];
    *(void*)(x3)[0] = 0; *(void*)(x3)[1] = 0;
    x3 = sp + 0x60;
    x0 = xzr;
    while (true) {
        if (x0 >= 0x44) {
            break;
        } else {
            stack_58 = x0;
            stack_b00 = x3;
            x4 = *(void*)(x3)[0]; x5 = *(void*)(x3)[1];
            x6 = *(void*)(x3 + 16)[0]; x7 = *(void*)(x3 + 16)[1];
            x3 = *(void*)(x3 + 0x20);
            stack_8[0] = x4; stack_8[1] = x5;
            stack_18[0] = x6; stack_18[1] = x7;
            x1 += 0xba0;
            x0 = sub_2f3790(sp + 8, x1, 0x28, x3);
            if (((w0 >> 0) & 1) == 0) {
                x0 = stack_58;
                if (x0 != 0) {
                }
            } else {
                x0 = stack_58;
            }
            x4 = stack_b00;
            x3 = x4 + 0x28;
            x0 += 1;
            continue;
        }
        break;
    }
    return x0;
}

