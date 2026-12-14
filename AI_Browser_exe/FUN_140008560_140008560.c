// FUN_140008560 @ 140008560

wchar_t * FUN_140008560(char *param_1,undefined8 param_2,_Cvtvec *param_3)

{
  int iVar1;
  size_t sVar2;
  wchar_t *pwVar3;
  longlong lVar4;
  ulonglong uVar5;
  char *pcVar6;
  size_t sVar7;
  wchar_t *pwVar8;
  wchar_t local_res8 [4];
  undefined8 local_res20;
  undefined8 local_38 [2];
  
  lVar4 = 0;
  local_res20 = 0;
  sVar2 = strlen(param_1);
  sVar7 = sVar2 + 1;
  pcVar6 = param_1;
  while ((sVar7 != 0 &&
         (iVar1 = _Mbrtowc(local_res8,pcVar6,sVar7,(mbstate_t *)&local_res20,param_3), 0 < iVar1)))
  {
    lVar4 = lVar4 + 1;
    pcVar6 = pcVar6 + iVar1;
    sVar7 = sVar7 - (longlong)iVar1;
  }
  uVar5 = lVar4 + 1;
  pwVar3 = _calloc_base(uVar5,2);
  if (pwVar3 != (wchar_t *)0x0) {
    local_38[0] = 0;
    pwVar8 = pwVar3;
    while ((uVar5 != 0 &&
           (iVar1 = _Mbrtowc(pwVar8,param_1,sVar2 + 1,(mbstate_t *)local_38,param_3), 0 < iVar1))) {
      pwVar8 = pwVar8 + 1;
      param_1 = param_1 + iVar1;
      uVar5 = uVar5 - 1;
    }
    *pwVar8 = L'\0';
    return pwVar3;
  }
                    /* WARNING: Subroutine does not return */
  FUN_140024e20();
}

