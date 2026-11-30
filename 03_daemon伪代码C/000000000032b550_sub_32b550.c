// sub_32b550 at 0x32b550, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32b550()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32b5ec:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_32b594:
    x2 = *(void*)(x2 + (x3 << 3));
    if (x2 == 0) {
label_32b5ac:
        x2 = 0x10090;
        x0 += x2;
        sub_32fb80();
        if (((w1 >> 0) & 1) == 0) {
            x0 = *(uint64_t*)0x698470;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    } else {
        x0 = x1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_20 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x27 = x0 + 0x10000;
    w2 = *(void*)(x27 + 0x131);
    if (((w2 >> 0) & 1) != 0) {
        goto label_32b5ac;
    } else {
        x2 = *(uint64_t*)0x6d9f78;
        if (x2 == 0) {
            goto label_32b5ac;
        } else {
            __asm("lsr x3, x1, #0x1a");
            if (x3 >= 0x400000 /* unsigned */) {
                sub_36bea0(0x400000);
                goto label_32b5ec;
            } else {
                goto label_32b594;
            }
        }
    }
}

