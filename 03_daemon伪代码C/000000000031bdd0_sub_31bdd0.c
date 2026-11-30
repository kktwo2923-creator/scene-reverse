// sub_31bdd0 at 0x31bdd0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31bdd0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x0 += 0xb48;
    sub_30b8d0();
    x1 += 0x604;
    w1 = *(uint64_t*)0x6e5604;
    if (w1 == 0) {
        x0 += 0xb48;
        sub_30bda0();
        x0 = 1;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_30 = x28;
        x27 += 0xb50;
        x5 = *(void*)(x27)[0]; x6 = *(void*)(x27)[1];
        x7 = *(uint64_t*)0x6bbb60;
        *(void*)(x28 + 0xa0) = xzr;
        x8 = *(uint64_t*)0x6bbb58;
        if (x8 == 0) {
            x8 = x28;
            *(uint64_t*)0x6bbb50 = x8;
        } else {
            x9 = x28;
            *(void*)(x8 + 0xa0) = x9;
        }
        x8 = stack_30;
        *(uint64_t*)0x6bbb58 = x8;
        x8 = *(uint64_t*)0x6bbb60;
        x8 += 1;
        *(uint64_t*)0x6bbb60 = w8;
        x8 += 0xa18;
        x8 = *(uint64_t*)0x6e6a18;
        if (x8 <= 0) {
            x0 += 0x350;
            x1 += 0xb48;
            sub_3651c0(x0, x1, 7, 8, 2);
            x0 = 1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x27 += 0xb50;
            *(void*)(x27)[0] = x5; *(void*)(x27)[1] = x6;
            *(uint64_t*)0x6bbb60 = w7;
            if (x6 != 0) {
                x1 = xzr;
                *(void*)(x6 + 0xa0) = x1;
            }
            x0 += 0xb48;
            sub_30bda0();
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        }
    }
}

