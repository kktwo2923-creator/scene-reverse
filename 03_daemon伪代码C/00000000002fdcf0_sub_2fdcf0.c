// sub_2fdcf0 at 0x2fdcf0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fdcf0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fde00:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
label_2fdd6c:
    x0 = x2 - 1;
label_2fdd8c:
    *(void*)(x3 + 4) = w0;
    x0 = stack_40;
    x1 = xzr;
    while (true) {
        x2 = *(void*)(x3 + 0x18);
        if (x1 <= x2 /* unsigned */) {
            x2 = *(void*)(x0 + 0x50);
            x4 = *(void*)(x3 + 16);
            x2 *= x1;
            x4 = -0x7f7f7f7f7f7f7f80;
            *(void*)(x2) = x4;
            x1 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    stack_40 = x1;
    stack_48 = w2;
    __asm("ubfx x2, x2, #0x3, #0xd");
    x3 = x2 - 1;
    sub_363310(*(void*)(x1 + 0x40), x2, x2, x3);
    x2 = stack_20;
    x3 = stack_38;
    *(void*)(x3 + 0x18) = x2;
    w2 = *(uint64_t*)0x6e5aa0;
    if (w2 != 0) {
        x0 = sub_36bbd0(x0, x1, *(void*)(x3 + 16));
        *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x2;
    }
    *(void*)(x3 + 16) = x0;
    w2 = stack_48;
    *(void*)(x3 + 2) = w2;
    x4 = x2;
    if (w4 == 0) {
label_2fdde8:
        x0 += 0x60;
        x1 += 0xe80;
        sub_364d90();
        goto label_2fde00;
    }
    if (w4 > 8 /* unsigned */) {
        x5 = 0x2492;
        if (w4 > w5 /* unsigned */) {
            x0 += 0x60;
            x1 += 0xe90;
            sub_364d90();
            goto label_2fdde8;
        } else {
            __asm("lsl x1, x2, #0x3");
            x1 -= x2;
            __asm("ubfx x0, x1, #0x3, #0xd");
        }
    } else {
        goto label_2fdd6c;
    }
    goto label_2fdd8c;
}

