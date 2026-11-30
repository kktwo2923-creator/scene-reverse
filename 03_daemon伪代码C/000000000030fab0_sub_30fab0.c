// sub_30fab0 at 0x30fab0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30fab0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        } else {
            break;
        }
    }
    stack_30 = x30;
    stack_8 = x29;
    sub_336a30(x0, x1, x2, x3);
    x0 = stack_38;
    if (x0 == 0) {
label_30faf0:
        x0 = stack_48;
        if (x0 != 0) {
label_30fb14:
            sub_31d8b0("objectnumbersetenvreadatrenameremovewaitidspliceSundayMondayFridayAugustminutesecondStringFormat[]byte' for netdnsdomain...", 6, x0, stack_50);
label_30faf8:
            x2 = *(void*)(x28 + 0x30);
            x3 = 2;
            sub_365130("", 0x3e, x2, w3);
            goto label_30fb14;
        } else {
            goto label_30faf8;
        }
    } else {
        x4 = x0 + 0x63;
        w4 = *(void*)(x4);
        goto label_30faf0;
    }
}

