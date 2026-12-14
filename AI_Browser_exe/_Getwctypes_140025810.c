// _Getwctypes @ 140025810

/* Library Function - Single Match
    _Getwctypes
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release, Visual Studio 2019 Release */

wchar_t * __cdecl _Getwctypes(wchar_t *param_1,wchar_t *param_2,short *param_3,_Ctypevec *param_4)

{
  GetStringTypeW(1,param_1,(int)((longlong)param_2 - (longlong)param_1 >> 1),(LPWORD)param_3);
  return param_2;
}

