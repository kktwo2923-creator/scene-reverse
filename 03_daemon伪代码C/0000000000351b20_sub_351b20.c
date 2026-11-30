// sub_351b20 at 0x351b20, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_351b20()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0xa0;
        if (x17 <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    x20 = sp - 0x120;
    *(void*)(x20 - 8)[0] = x29; *(void*)(x20 - 8)[1] = x30;
    stack_128 = x0;
    x1 = sp + 0x78;
    *(void*)(x1)[0] = xzr; *(void*)(x1)[1] = xzr;
    *(void*)(x1 + 16)[0] = xzr; *(void*)(x1 + 16)[1] = xzr;
    *(void*)(x1 + 0x20)[0] = xzr; *(void*)(x1 + 0x20)[1] = xzr;
    *(void*)(x1 + 0x30) = xzr;
    stack_78 = x0;
    sub_3579d0(x1);
    x1 = stack_80;
    if (x1 != 0) {
label_351b74:
        x0 = xzr;
        x1 = xzr;
        x2 = xzr;
        while (true) {
label_351bb0:
            stack_58 = x0;
            x1 += 1;
            x0 = sub_367680(stack_90, x1, x2);
            stack_110 = x0;
            sub_367680(stack_80, x1);
            x2 = sp + 0xb0;
            *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
            *(void*)(x2 + 16)[0] = xzr; *(void*)(x2 + 16)[1] = xzr;
            *(void*)(x2 + 0x20)[0] = xzr; *(void*)(x2 + 0x20)[1] = xzr;
            *(void*)(x2 + 0x30)[0] = xzr; *(void*)(x2 + 0x30)[1] = xzr;
            *(void*)(x2 + 0x40)[0] = xzr; *(void*)(x2 + 0x40)[1] = xzr;
            *(void*)(x2 + 0x50) = xzr;
            x3 = stack_128;
            stack_b0 = x3;
            x4 = stack_110;
            x5 = stack_60;
            stack_c0[0] = x4; stack_c0[1] = x5;
            stack_d0[0] = x0; stack_d0[1] = x1;
            x1 = stack_88;
            stack_e0 = x1;
            x1 = stack_98;
            stack_f0 = x1;
            x1 = stack_58;
            x4 = stack_68;
            if (x1 < x4 /* unsigned */) {
                x4 += 0x8a0;
                sub_366eb0(stack_70, x4, x1, 1);
                x3 = stack_128;
                x4 = x1;
                x1 = x2;
                x2 = sp + 0xb0;
            } else {
                x0 = stack_70;
            }
        }
label_351cdc:
        stack_78 = xzr;
        sub_3579d0(sp + 0x78);
        x0 = stack_70;
        x1 = stack_50;
        x2 = stack_58;
        return x0;
    } else {
        x3 = stack_90;
        if (x3 == 0) {
            x0 = xzr;
            x1 = xzr;
            x2 = xzr;
            return x0;
        } else {
            goto label_351b74;
        }
    }
label_351b9c:
    sub_3579d0(sp + 0x78);
    x0 = stack_58;
    x1 = stack_50;
    x2 = stack_70;
    goto label_351bb0;
    stack_70 = x0;
    stack_50 = x4;
    stack_58 = x1;
    x5 = 0x58;
    x5 *= x4;
    x5 -= 0x58;
    x5 = x0 + x5;
    w6 = *(uint64_t*)0x6e5aa0;
    if (w6 != 0) {
        stack_108 = x5;
        x0 += 0x8a0;
        sub_30e8e0(x0, x5);
        x0 = stack_70;
        x1 = stack_58;
        x2 = sp + 0xb0;
        x3 = stack_128;
        x4 = stack_50;
        x5 = stack_108;
    }
    0 = *(void*)(x2)[0]; 0 = *(void*)(x2)[1];
    *(void*)(x5)[0] = 0; *(void*)(x5)[1] = 0;
    0 = *(void*)(x2 + 0x20)[0]; 0 = *(void*)(x2 + 0x20)[1];
    *(void*)(x5 + 0x20)[0] = 0; *(void*)(x5 + 0x20)[1] = 0;
    0 = *(void*)(x2 + 0x40);
    *(void*)(x5 + 0x40) = 0;
    x25 = *(void*)(x2 + 0x50);
    *(void*)(x5 + 0x50) = x25;
    x2 = stack_a0;
    if (x2 != 0) {
        goto label_351b9c;
    }
    goto label_351cdc;
}

