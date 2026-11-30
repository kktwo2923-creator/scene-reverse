// sub_357470 at 0x357470, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_357470()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_357550:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_3574ac:
    x0 = stack_38;
    x1 = stack_40;
    x2 = xzr;
    x3 = xzr;
    x4 = xzr;
    x5 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x0 = sub_2f3b00(x0, x1, 0x5b);
    if (((x0 >> 63) & 1) != 0) {
        goto label_3574ac;
    } else {
        x1 = stack_40;
        x6 = x1 - 1;
        x7 = stack_38;
        while (true) {
            if (x1 <= x6 /* unsigned */) {
                goto label_357548;
            } else {
                w8 = *(void*)(x7 + x6);
                if (w8 != 0x5d) {
                    x6 -= 1;
                    continue;
                } else {
                    break;
                }
            }
        }
        if (x0 < x6) {
            x8 = x1 - x6;
            x5 = x8 - 1;
            x8 = xzr - x5;
            x6 += 1;
            x6 &= ((int64_t)x8 >> 63);
            x4 = x7 + x6;
            x1 = x0;
            x2 = "class0-cameratarget\t/cpusetkswapd0displaychunked.rodataSurfacedevfreqgpubusy0-1,5-6pid < 1balancestandby_zygoteCluster/o...";
            x3 = 5;
            x0 = x7;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x0 = x7;
            x2 = xzr;
            x3 = xzr;
            x4 = xzr;
            x5 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
label_357548:
    sub_36bea0();
    goto label_357550;
}

