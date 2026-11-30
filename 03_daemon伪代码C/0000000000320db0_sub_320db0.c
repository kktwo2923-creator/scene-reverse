// sub_320db0 at 0x320db0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_320db0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    stack_28 = x0;
    x27 = *(void*)(x0);
    x1 = x0 + 0x48;
    x1 = *(void*)(x1);
    x0 = sub_320e60(x0, x1);
    x1 = stack_10;
    if (x0 >= x1 /* unsigned */) {
        x2 = stack_28;
        x3 = x2 + 0x50;
        x3 = *(void*)(x3);
        x2 = *(void*)(x2 + 0x58);
        __asm("csel x4, x3, x1, hi");
        xzr = x2 + 1;
        if (xzr == 0) {
label_320e28:
            x2 = x4;
        } else {
            x2 += 0x10000;
            if (x4 >= x2 /* unsigned */) {
                goto label_320e28;
            }
        }
    } else {
        x2 = x0;
        x3 = xzr;
    }
    x0 = x2;
    x1 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

