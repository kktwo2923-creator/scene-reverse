// sub_31e310 at 0x31e310, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31e310()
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
    w2 = *(void*)(x0)[0]; w3 = *(void*)(x0)[1];
    x2 = x3 - x2;
    if (w2 != 0x100) {
        x2 = x0 + 8;
        x3 &= 0xff;
        *(void*)(x2 + (x3 << 3)) = x1;
        w2 = *(void*)(x0 + 4);
        x2 += 1;
        *(void*)(x0 + 4) = w2;
    }
    if (/* Eq */ flags) {
        stack_30 = x1;
        sub_31e470(x0, 0x80);
        x2 = stack_28;
        w3 = *(void*)(x2)[0]; w4 = *(void*)(x2)[1];
        x3 = x4 - x3;
        if (w3 == 0x100) {
            sub_365130("", 0x1a);
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x1 = x2 + 8;
            x3 = x4 & 0xff;
            x4 = stack_30;
            *(void*)(x1 + (x3 << 3)) = x4;
            w1 = *(void*)(x2 + 4);
            x1 += 1;
            *(void*)(x2 + 4) = w1;
            x0 = 1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        x2 = *(void*)(x0 + 0x808);
        x2 += 1;
        *(void*)(x0 + 0x808) = x2;
        if (x2 < 0x40) {
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            *(void*)(x0 + 0x808) = xzr;
            w2 = *(void*)(x0)[0]; w3 = *(void*)(x0)[1];
            x2 = x3 - x2;
            __asm("ubfx x2, x2, #0x1, #0x1f");
            x3 = 16;
            __asm("csel x1, x3, x2, hi");
            if (w1 <= 4 /* unsigned */) {
                x0 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x2 = x0 + 0x818;
                x2 = *(void*)(x2);
                while (true) {
                    if (x2 == 0) {
                        break;
                    } else {
                        x3 = x2 + 0x20;
                        x4 = x2 + 0x24;
                        w3 = *(void*)(x3);
                        w4 = *(void*)(x4);
                        if (w4 == w3) {
                            x3 = x2 + 0x18;
                            x2 = *(void*)(x3);
                            continue;
                        } else {
                            break;
                        }
                        break;
                    }
                    break;
                }
                if (x2 != 0) {
                    x0 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    sub_31e470();
                    x0 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    }
}

