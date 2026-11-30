// sub_30f9d0 at 0x30f9d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30f9d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30fa90:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_30fa30:
    x1 += 0x40;
    x1 += ((uint64_t)x2 >> 3);
label_30fa48:
    x2 &= 7;
    x3 = 1;
    __asm("lsl x2, x3, x2");
    w1 = *(void*)(x1);
    x1 &= x2;
    __asm("ubfx x1, x1, #0x0, #0x8");
    __asm("cset x0, ne");
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x0 = sub_363970(x0, xzr, xzr);
    if (x0 == 0) {
        x0 = 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = *(void*)(x1 + 0x68);
        x3 -= 16;
        if (x3 > 0x1f0 /* unsigned */) {
            x3 = *(void*)(x1 + 0x48);
            x27 = *(void*)(x3);
            x1 = x3 + ((uint64_t)x2 >> 3);
            goto label_30fa48;
        } else {
            __asm("lsr x3, x2, #0x3");
            x1 = *(void*)(x1 + 0x18);
            x4 = 0x1f80;
            x1 += x4;
            x27 = *(void*)(x1);
            if (x3 >= 0x3f /* unsigned */) {
                sub_36bea0(0x3f);
                goto label_30fa90;
            } else {
                goto label_30fa30;
            }
        }
    }
}

