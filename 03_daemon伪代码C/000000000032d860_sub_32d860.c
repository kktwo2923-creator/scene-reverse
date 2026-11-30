// sub_32d860 at 0x32d860, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32d860()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    if (x1 != 1) {
        if (x1 > 0x40 /* unsigned */) {
            sub_32d9f0();
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            sub_32d910();
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        x27 = *(void*)(x0);
        __asm("lsr x2, x2, #0x6");
        while (true) {
            if (x2 >= 8 /* unsigned */) {
                goto label_32d8dc;
            } else {
                x3 = *(void*)(x0 + (x2 << 3));
                __asm("mvn x3, x3");
                if (x3 == 0) {
                    x2 += 1;
                    continue;
                } else {
                    goto label_32d8cc;
                }
                break;
            }
            break;
        }
label_32d8e0:
        x0 = x2;
        x1 = x0;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_32d8cc:
    __asm("rbit x3, x3");
    __asm("clz x3, x3");
    x2 = x3 + (x2 << 6);
    goto label_32d8e0;
label_32d8dc:
    x2 = -1;
    goto label_32d8e0;
}

