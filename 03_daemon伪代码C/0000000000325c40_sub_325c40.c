// sub_325c40 at 0x325c40, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_325c40()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_325df0:
            sub_369b70(x0, x1, x2, x30);
            continue;
        }
    }
label_325d1c:
    x0 += 0x930;
    sub_30b8d0();
    x0 += 0x948;
    sub_3287a0(x0, stack_20);
    x0 += 0x930;
    sub_30bda0();
label_325d54:
    x0 = xzr;
    x1 = xzr;
    while (true) {
        x2 = x0 + 0x800;
        if (x2 > 0x8000 /* unsigned */) {
            break;
        } else {
            stack_28 = x0;
            stack_30 = x1;
            x1 = stack_20;
            x1 = *(void*)(x1 + 0x18);
            x0 = x1 + x0;
            stack_40 = x0;
            *(void*)(x0 + 16) = xzr;
            sub_30b0b0(x0, x1, x2);
            x0 = stack_28;
            if (x0 != 0) {
                sub_325e60(stack_40);
                x0 = stack_30;
            } else {
                x0 = stack_40;
            }
            x1 = x0;
            x0 = stack_38;
            continue;
        }
        break;
    }
    x0 = x1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_60 = x30;
    stack_8 = x29;
    x1 = *(uint64_t*)0x6bb8a8;
    if (x1 != 0) {
        x0 += 0x8a8;
        x0 = sub_30afd0();
        if (x0 != 0) {
            x2 = *(void*)(x0 + 16);
            if (x2 != 0) {
label_325ddc:
                sub_365130("mptybad use of bucket.mpbad use of bucket.bpruntime: double waitforcegc: phase errorgopark: bad g statusgo of nil func v...", 0x14);
                goto label_325df0;
            }
        }
    } else {
        x0 = xzr;
    }
    if (x0 == 0) {
        stack_20 = xzr;
        x1 = *(uint64_t*)0x6bb938;
        if (x1 != 0) {
            x0 += 0x930;
            sub_30b8d0();
            x1 = *(uint64_t*)0x6bb938;
            stack_20 = x1;
            if (x1 != 0) {
                x0 += 0x938;
                sub_328700();
                x0 += 0x948;
                sub_3287a0(x0, stack_20);
            }
            x0 += 0x930;
            sub_30bda0();
        }
        x1 = stack_20;
        if (x1 != 0) {
            goto label_325d54;
        } else {
            x0 = &sub_325e00;
            x1 = sp + 0x20;
            stack_48[0] = x0; stack_48[1] = x1;
            x0 = sp + 0x48;
            sub_3699f0(x0);
            x0 = stack_20;
            if (x0 == 0) {
                sub_365130("", 13);
                goto label_325ddc;
            } else {
                goto label_325d1c;
            }
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

