// FUN_14002d0dc @ 14002d0dc

ulonglong FUN_14002d0dc(undefined1 (*param_1) [32],ulonglong param_2)

{
  undefined1 auVar1 [32];
  undefined1 *puVar2;
  undefined1 (*pauVar3) [32];
  ulonglong uVar4;
  undefined1 auVar5 [16];
  
  pauVar3 = param_1;
  if (DAT_140071368 < 5) {
    if (DAT_140071368 < 1) {
      for (; (pauVar3 != (undefined1 (*) [32])(*param_1 + param_2) && ((*pauVar3)[0] != '\0'));
          pauVar3 = (undefined1 (*) [32])(*pauVar3 + 1)) {
      }
    }
    else {
      uVar4 = (ulonglong)((uint)param_1 & 0xf);
      uVar4 = -(ulonglong)(uVar4 != 0) & 0x10 - uVar4;
      if (param_2 < uVar4) {
        uVar4 = param_2;
      }
      for (; (pauVar3 != (undefined1 (*) [32])(*param_1 + uVar4) && ((*pauVar3)[0] != '\0'));
          pauVar3 = (undefined1 (*) [32])(*pauVar3 + 1)) {
      }
      if ((longlong)pauVar3 - (longlong)param_1 != uVar4) {
        return (longlong)pauVar3 - (longlong)param_1;
      }
      puVar2 = *pauVar3;
      while ((pauVar3 != (undefined1 (*) [32])(puVar2 + (param_2 - uVar4 & 0xfffffffffffffff0)) &&
             (auVar5[0] = -((*pauVar3)[0] == '\0'), auVar5[1] = -((*pauVar3)[1] == '\0'),
             auVar5[2] = -((*pauVar3)[2] == '\0'), auVar5[3] = -((*pauVar3)[3] == '\0'),
             auVar5[4] = -((*pauVar3)[4] == '\0'), auVar5[5] = -((*pauVar3)[5] == '\0'),
             auVar5[6] = -((*pauVar3)[6] == '\0'), auVar5[7] = -((*pauVar3)[7] == '\0'),
             auVar5[8] = -((*pauVar3)[8] == '\0'), auVar5[9] = -((*pauVar3)[9] == '\0'),
             auVar5[10] = -((*pauVar3)[10] == '\0'), auVar5[0xb] = -((*pauVar3)[0xb] == '\0'),
             auVar5[0xc] = -((*pauVar3)[0xc] == '\0'), auVar5[0xd] = -((*pauVar3)[0xd] == '\0'),
             auVar5[0xe] = -((*pauVar3)[0xe] == '\0'), auVar5[0xf] = -((*pauVar3)[0xf] == '\0'),
             (((((((((((((((SUB161(auVar5 >> 7,0) & 1) == 0 && (SUB161(auVar5 >> 0xf,0) & 1) == 0)
                         && (SUB161(auVar5 >> 0x17,0) & 1) == 0) &&
                        (SUB161(auVar5 >> 0x1f,0) & 1) == 0) && (SUB161(auVar5 >> 0x27,0) & 1) == 0)
                      && (SUB161(auVar5 >> 0x2f,0) & 1) == 0) && (SUB161(auVar5 >> 0x37,0) & 1) == 0
                     ) && (SUB161(auVar5 >> 0x3f,0) & 1) == 0) &&
                   (SUB161(auVar5 >> 0x47,0) & 1) == 0) && (SUB161(auVar5 >> 0x4f,0) & 1) == 0) &&
                 (SUB161(auVar5 >> 0x57,0) & 1) == 0) && (SUB161(auVar5 >> 0x5f,0) & 1) == 0) &&
               (SUB161(auVar5 >> 0x67,0) & 1) == 0) && (SUB161(auVar5 >> 0x6f,0) & 1) == 0) &&
             (SUB161(auVar5 >> 0x77,0) & 1) == 0) && -1 < auVar5[0xf]))) {
        pauVar3 = (undefined1 (*) [32])(*pauVar3 + 0x10);
      }
      for (; (pauVar3 != (undefined1 (*) [32])(*param_1 + param_2) && ((*pauVar3)[0] != '\0'));
          pauVar3 = (undefined1 (*) [32])(*pauVar3 + 1)) {
      }
    }
  }
  else {
    uVar4 = (ulonglong)((uint)param_1 & 0x1f);
    uVar4 = -(ulonglong)(uVar4 != 0) & 0x20 - uVar4;
    if (param_2 < uVar4) {
      uVar4 = param_2;
    }
    for (; (pauVar3 != (undefined1 (*) [32])(*param_1 + uVar4) && ((*pauVar3)[0] != '\0'));
        pauVar3 = (undefined1 (*) [32])(*pauVar3 + 1)) {
    }
    if ((longlong)pauVar3 - (longlong)param_1 != uVar4) {
      return (longlong)pauVar3 - (longlong)param_1;
    }
    puVar2 = *pauVar3;
    while ((pauVar3 != (undefined1 (*) [32])(puVar2 + (param_2 - uVar4 & 0xffffffffffffffe0)) &&
           (auVar1 = vpcmpeqb_avx2(SUB6432(ZEXT1664((undefined1  [16])0x0),0),*pauVar3),
           (((((((((((((((((((((((((((((((SUB321(auVar1 >> 7,0) & 1) == 0 &&
                                        (SUB321(auVar1 >> 0xf,0) & 1) == 0) &&
                                       (SUB321(auVar1 >> 0x17,0) & 1) == 0) &&
                                      (SUB321(auVar1 >> 0x1f,0) & 1) == 0) &&
                                     (SUB321(auVar1 >> 0x27,0) & 1) == 0) &&
                                    (SUB321(auVar1 >> 0x2f,0) & 1) == 0) &&
                                   (SUB321(auVar1 >> 0x37,0) & 1) == 0) &&
                                  (SUB321(auVar1 >> 0x3f,0) & 1) == 0) &&
                                 (SUB321(auVar1 >> 0x47,0) & 1) == 0) &&
                                (SUB321(auVar1 >> 0x4f,0) & 1) == 0) &&
                               (SUB321(auVar1 >> 0x57,0) & 1) == 0) &&
                              (SUB321(auVar1 >> 0x5f,0) & 1) == 0) &&
                             (SUB321(auVar1 >> 0x67,0) & 1) == 0) &&
                            (SUB321(auVar1 >> 0x6f,0) & 1) == 0) &&
                           (SUB321(auVar1 >> 0x77,0) & 1) == 0) && SUB321(auVar1 >> 0x7f,0) == '\0')
                         && (SUB321(auVar1 >> 0x87,0) & 1) == 0) &&
                        (SUB321(auVar1 >> 0x8f,0) & 1) == 0) && (SUB321(auVar1 >> 0x97,0) & 1) == 0)
                      && (SUB321(auVar1 >> 0x9f,0) & 1) == 0) && (SUB321(auVar1 >> 0xa7,0) & 1) == 0
                     ) && (SUB321(auVar1 >> 0xaf,0) & 1) == 0) &&
                   (SUB321(auVar1 >> 0xb7,0) & 1) == 0) && SUB321(auVar1 >> 0xbf,0) == '\0') &&
                 (SUB321(auVar1 >> 199,0) & 1) == 0) && (SUB321(auVar1 >> 0xcf,0) & 1) == 0) &&
               (SUB321(auVar1 >> 0xd7,0) & 1) == 0) && (SUB321(auVar1 >> 0xdf,0) & 1) == 0) &&
             (SUB321(auVar1 >> 0xe7,0) & 1) == 0) && (SUB321(auVar1 >> 0xef,0) & 1) == 0) &&
           (SUB321(auVar1 >> 0xf7,0) & 1) == 0) && -1 < auVar1[0x1f]))) {
      pauVar3 = pauVar3 + 1;
    }
    for (; (pauVar3 != (undefined1 (*) [32])(*param_1 + param_2) && ((*pauVar3)[0] != '\0'));
        pauVar3 = (undefined1 (*) [32])(*pauVar3 + 1)) {
    }
  }
  return (longlong)pauVar3 - (longlong)param_1;
}

