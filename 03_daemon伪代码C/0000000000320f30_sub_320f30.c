// sub_320f30 at 0x320f30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_320f30()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_321010:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_320fd8:
    x1 = x0;
    x0 = x2;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x0 = sub_320db0(x0);
    x2 = stack_28;
    x3 = *(void*)(x2 + 0x98);
    if (x0 <= x3 /* unsigned */) {
        x1 = x0;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x4 = x0 - x3;
        __asm("lsr x4, x4, #0x6");
        x5 = 0x2d;
        x5 = x4 * x5;
        x6 = 0x3d;
        x4 *= x6;
        __asm("csel x3, x3, x1, lo");
        __asm("csel x3, x5, x3, lo");
        if (x0 <= 0x400000 /* unsigned */) {
label_320f9c:
            x5 = x4;
        } else {
            x5 = x0 - 0x400000;
            if (x4 >= x5 /* unsigned */) {
                goto label_320f9c;
            }
        }
        x2 += 0x18;
        x2 = *(void*)(x2);
        x4 = x0 - x2;
        __asm("csel x5, x3, x5, lo");
        __asm("csel x2, x3, x4, lo");
        __asm("csel x2, x3, x2, lo");
        __asm("csel x2, x5, x2, hi");
        if (x0 < x2 /* unsigned */) {
            sub_365130("produced a trigger greater than the heap goaltried to r", 0x2d);
            goto label_321010;
        } else {
            goto label_320fd8;
        }
    }
}

