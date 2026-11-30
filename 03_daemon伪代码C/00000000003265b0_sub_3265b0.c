// sub_3265b0 at 0x3265b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3265b0()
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
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    x27 = *(void*)(x0);
    x5 = 0x18ae0;
    x5 += x0;
    x2 += 0x368;
    x4 += 0xb88;
    sub_316330(x5, 0xa0, x2, x0);
    x5 = 0x18b28;
    x6 = stack_48;
    x4 += 0xba0;
    sub_316330(x5 + x6, 0x38, xzr, xzr);
    x5 = 0x18b70;
    x6 = stack_48;
    x4 += 0xb90;
    sub_316330(x5 + x6, 0x8f8, xzr, xzr);
    x5 = 0x18bb8;
    x6 = stack_48;
    x4 += 0xba8;
    sub_316330(x5 + x6, 0x38, xzr, xzr);
    x5 = 0x18c00;
    x6 = stack_48;
    x4 += 0xba8;
    sub_316330(x5 + x6, 0x38, xzr, xzr);
    x5 = 0x18c48;
    x6 = stack_48;
    x4 += 0xba8;
    sub_316330(x5 + x6, 0x38, xzr, xzr);
    x5 = 0x18c90;
    x6 = stack_48;
    x4 += 0xba8;
    sub_316330(x5 + x6, 0x18, xzr, xzr);
    x5 = 0x18cd8;
    x6 = stack_48;
    x4 += 0xba8;
    sub_316330(x5 + x6, 0x20, xzr, xzr);
    x5 = 0x18d20;
    x6 = stack_48;
    x4 += 0xba8;
    sub_316330(x5 + x6, 0x20, xzr, xzr);
    x5 = 0x18d68;
    x6 = stack_48;
    x4 += 0xba8;
    sub_316330(x5 + x6, 0x20, xzr, xzr);
    x5 = 0x18e40;
    x6 = stack_48;
    x4 += 0xba8;
    sub_316330(x5 + x6, 0x20, xzr, xzr);
    x5 = 0x18db0;
    x6 = stack_48;
    x4 += 0xba0;
    sub_316330(x5 + x6, 0x20, xzr, xzr);
    x5 = 0x18df8;
    x6 = stack_48;
    x4 += 0xba8;
    sub_316330(x5 + x6, 0x20, xzr, xzr);
    x5 = 0x18e90;
    x6 = stack_48;
    x4 += 0xba8;
    sub_316330(x5 + x6, 0x18, xzr, xzr);
    x1 = stack_48;
    x27 = x1 + 0x18000;
    *(void*)(x27 + 0xb20) = wzr;
    x0 = xzr;
    while (true) {
        if (x0 < 0x88) {
            x4 = 0x102e0;
            x4 = x1 + x4;
            x4 += (x0 << 8);
            *(void*)(x4) = w0;
            x0 += 1;
            continue;
        } else {
            break;
        }
        break;
    }
    x2 += 0xba0;
    sub_32a860(x1 + 8, x1, x2, xzr);
    x0 += 0x5e8;
    x4 += 0xba8;
    sub_316330(x0, 0x200, xzr, xzr);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

