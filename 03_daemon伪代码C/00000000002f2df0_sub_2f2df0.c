// sub_2f2df0 at 0x2f2df0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f2df0()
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
    stack_30 = x30;
    stack_8 = x29;
    x0 += 0xe40;
    x0 = sub_30e0a0();
    x1 += 0x5a8;
    x2 = x0;
    x24 = 5;
    while (true) {
        0 = *(void*)(x1)[0]; 0 = *(void*)(x1)[1];
        *(void*)(x0)[0] = 0; *(void*)(x0)[1] = 0;
        0 = *(void*)(x1)[0]; 0 = *(void*)(x1)[1];
        *(void*)(x0)[0] = 0; *(void*)(x0)[1] = 0;
        x24 -= 1;
        if (x24 == 0) break;
    }
    w1 = *(uint64_t*)0x6e5aa0;
    if (w1 != 0) {
        x8 = *(void*)(x2 + 0xb0);
        x9 = *(void*)(x2 + 0xd0);
        x10 = *(void*)(x2 + 0xf0);
        sub_36bc30(x0, x1, x2, *(void*)(x2 + 16), *(void*)(x2 + 0x30), *(void*)(x2 + 0x50), *(void*)(x2 + 0x70), *(void*)(x2 + 0x90));
        *(void*)(x25)[0] = x3; *(void*)(x25)[1] = x4;
        *(void*)(x25 + 16)[0] = x5; *(void*)(x25 + 16)[1] = x6;
        *(void*)(x25 + 0x20)[0] = x7; *(void*)(x25 + 0x20)[1] = x8;
        *(void*)(x25 + 0x30)[0] = x9; *(void*)(x25 + 0x30)[1] = x10;
        sub_36bbf0(x0, x1, x2, *(uint64_t*)0x6b98b0, *(void*)(x2 + 0x110), *(void*)(x2 + 0x130));
        *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x5;
        *(void*)(x25 + 16)[0] = x2; *(void*)(x25 + 16)[1] = x3;
    }
    x3 += 0x500;
    *(void*)(x2 + 16) = x3;
    x3 += 0x501;
    *(void*)(x2 + 0x30) = x3;
    x3 += 0x502;
    *(void*)(x2 + 0x50) = x3;
    x3 += 0x503;
    *(void*)(x2 + 0x70) = x3;
    x3 += 0x504;
    *(void*)(x2 + 0x90) = x3;
    x3 += 0x505;
    *(void*)(x2 + 0xb0) = x3;
    x3 += 0x506;
    *(void*)(x2 + 0xd0) = x3;
    x3 += 0x507;
    *(void*)(x2 + 0xf0) = x3;
    x3 += 0x508;
    *(void*)(x2 + 0x110) = x3;
    x3 += 0x50a;
    *(void*)(x2 + 0x130) = x3;
    x3 = 10;
    *(uint64_t*)0x6b98c0 = x3;
    x27 += 0x8b0;
    *(void*)(x27)[0] = x2; *(void*)(x27)[1] = x3;
    sub_2f2f60("oidvivo_tsmtk-kpdHeadsetbatterylahainadumpsyssuccessmsmnilesdm778go1_asiccliffs7addressinvalidexpirednot-you@Replayconne...", 7);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

