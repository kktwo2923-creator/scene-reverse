// sub_31ec10 at 0x31ec10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31ec10()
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
    x0 += 0xa70;
    sub_30b8d0();
    w1 = *(uint64_t*)0x6e5600;
    if (w1 != 0) {
label_31ec5c:
        x0 += 0xa70;
        sub_30bda0();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = *(uint64_t*)0x6bba78;
        if (x2 == 0) {
            goto label_31ec5c;
        } else {
            while (true) {
                if (x2 == 0) {
                    break;
                } else {
                    x3 = *(void*)(x2 + 8);
                    x4 = x2 + 16;
                    w4 = *(void*)(x4);
                    __asm("ubfx x4, x4, #0x0, #0x8");
                    if (w4 != 0) {
                        stack_18 = x2;
                        x0 += 0xa78;
                        sub_30b2c0(x0, x2, x2, x3);
                        sub_31eb50(stack_18);
                        x2 = *(uint64_t*)0x6e18b8;
                        x3 = *(uint64_t*)0x6e1888;
                        x2 -= x3;
                        *(uint64_t*)0x6e18b8 = x2;
                        x2 = *(uint64_t*)0x6e18a0;
                        x3 = stack_18;
                        *(void*)(x3) = x2;
                        *(uint64_t*)0x6e18a0 = x3;
                        x3 = stack_20;
                    }
                    x2 = x3;
                    continue;
                }
                break;
            }
            x0 += 0xa70;
            sub_30bda0();
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

