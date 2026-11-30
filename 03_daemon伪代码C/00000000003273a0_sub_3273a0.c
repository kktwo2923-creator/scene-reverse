// sub_3273a0 at 0x3273a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3273a0()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
            sub_36d420(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x1 = *(void*)(x28 + 0x30);
    x1 = *(void*)(x1 + 0xd0);
    if (x1 == 0) {
        x1 = 0x18ae0;
        x0 += x1;
        sub_316400();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = *(void*)(x1 + 0xdc8);
        if (x2 == 0) {
            stack_38 = x0;
            stack_20 = x1;
            x2 = xzr;
label_327460:
            if (x2 < 0x40) {
label_32742c:
                x1 += 0xdd0;
                stack_18 = x1;
                x1 = 0x18ae0;
                x0 += x1;
                x0 = sub_316400(x0, x1, x2);
                x1 = stack_10;
                x2 = stack_18;
                *(void*)(x2 + (x1 << 3)) = x0;
                x2 = x1 + 1;
                x0 = stack_38;
                x1 = stack_20;
                goto label_327460;
            }
            x2 = 0x40;
            *(void*)(x1 + 0xdc8) = x2;
        }
        x2 = *(void*)(x1 + 0xdc8);
        x2 -= 1;
        if (x2 >= 0x80 /* unsigned */) {
            sub_36bea0(0x80);
            goto label_32742c;
        }
        x3 = x1 + 0xdd0;
        x0 = *(void*)(x3 + (x2 << 3));
        *(void*)(x1 + 0xdc8) = x2;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

