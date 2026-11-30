// sub_2fdff0 at 0x2fdff0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fdff0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fe194:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        }
    }
label_2fe010:
    x5 = *(void*)(x0 + 0x18);
    x6 = x5 & ((uint64_t)x2 >> 7);
    x7 = xzr;
    while (true) {
        x8 = *(void*)(x1 + 0x50);
        x9 = *(void*)(x0 + 16);
        x8 *= x6;
        stack_30 = x8;
        x9 = *(void*)(x8);
        x9 &= -0x7f7f7f7f7f7f7f80;
        if (x9 == 0) {
            x8 = x7 + x6;
            x8 += 1;
            x6 = x8 & x5;
            x7 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_48 = x0;
    stack_58 = x2;
    x5 = *(void*)(x1 + 0x58);
    __asm("rbit x6, x9");
    __asm("clz x6, x6");
    stack_28 = x6;
    __asm("lsr x7, x6, #0x3");
    x5 *= x7;
    x5 += 8;
    x9 = x8 + x5;
    w10 = *(void*)(x1 + 0x68);
    if (((w10 >> 2) & 1) == 0) {
        stack_50 = x1;
        sub_3637a0(*(void*)(x1 + 0x30), x9, x3, x3, x4, x5, x6, x7);
        x0 = stack_48;
        x1 = stack_50;
        x2 = stack_58;
        x4 = stack_68;
        x6 = stack_28;
        x7 = stack_20;
    } else {
        w9 = *(uint64_t*)0x6e6aa0;
        if (w9 != 0) {
            x9 = *(void*)(x8 + x5);
            sub_36bbd0();
            *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x9;
        }
        *(void*)(x8 + x5) = x3;
    }
    x3 = *(void*)(x1 + 0x58)[0]; x5 = *(void*)(x1 + 0x58)[1];
    x3 = x7 * x3;
    x5 = stack_30;
    x3 += 8;
    x7 = x3 + x5;
    w8 = *(void*)(x1 + 0x68);
    if (((w8 >> 3) & 1) == 0) {
        sub_3637a0(*(void*)(x1 + 0x38), x7, x4);
        x0 = stack_48;
        x2 = stack_58;
        x6 = stack_28;
    } else {
        w1 = *(uint64_t*)0x6e6aa0;
        if (w1 != 0) {
            sub_36bbd0(x0, *(void*)(x5 + x3));
            *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x1;
        }
        *(void*)(x5 + x3) = x4;
    }
    w1 = *(void*)(x0 + 4);
    x1 -= 1;
    *(void*)(x0 + 4) = w1;
    w1 = *(void*)(x0);
    x1 += 1;
    *(void*)(x0) = w1;
    x0 = stack_30;
    x1 = x2 & 0x7f;
    x0 += ((uint64_t)x6 >> 3);
    *(void*)(x0) = w1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    w5 = *(void*)(x0 + 4);
    if (w5 == 0) {
        x0 += 0x60;
        x1 += 0xea0;
        sub_364d90();
        goto label_2fe194;
    }
    goto label_2fe010;
}

